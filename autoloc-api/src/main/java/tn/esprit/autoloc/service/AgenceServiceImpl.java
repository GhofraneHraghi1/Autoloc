package tn.esprit.autoloc.service;

import org.springframework.scheduling.annotation.Scheduled;
import java.time.ZoneId;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employee;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.MultipleResultsException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.io.IAgenceReporter; // IMPORT MIS À JOUR
import tn.esprit.autoloc.io.AgenceReporterFactory; // IMPORT MIS À JOUR
import tn.esprit.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.io.ReportType;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.web.dto.AgenceVehiculeCountDTO;

import java.time.LocalDateTime;
import java.util.List;

@Primary
@Service
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long> implements IAgenceService {

    private final IVehiculeService vehiculeService;
    private final IEmployeService employeeService;
    private final IAgenceRepository agenceRepository;

    public AgenceServiceImpl(IAgenceRepository agenceRepository,
                             IVehiculeService vehiculeService,
                             IEmployeService employeeService) {
        super(agenceRepository);
        this.vehiculeService = vehiculeService;
        this.employeeService = employeeService;
        this.agenceRepository = agenceRepository;
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence agence) {
        return agence.getIdAgence();
    }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setVille(source.getVille());
        target.setAdresse(source.getAdresse());
        target.setTelephone(source.getTelephone());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agence != null
                && Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public boolean hasVehicules(Long id) {
        Agence agence = findById(id);
        return agence.getVehicules() != null && !agence.getVehicules().isEmpty();
    }

    // --- MÉTHODE SIMULER MISE À JOUR POUR UTILISER LE NOUVEAU REPORTER ---
    @Override
    public String simuler(Long idAgence, int nombreJours, VehiculeOffre offre) {
        Agence agence = this.findById(idAgence);

        // Utilisation de la nouvelle Factory
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);

        StringBuilder header = new StringBuilder();
        header.append("=== RAPPORT AGENCE ===\n");
        header.append("ID : ").append(agence.getIdAgence()).append("\n");
        header.append("Nom : ").append(agence.getNom()).append("\n");
        header.append("Téléphone : ").append(agence.getTelephone()).append("\n");
        header.append("----------------------\n");
        reporter.putHeader(header.toString());

        double total = 0;
        if (agence.getVehicules() != null && !agence.getVehicules().isEmpty()) {
            for (Vehicule v : agence.getVehicules()) {
                total += vehiculeService.calculTarif(v.getIdVehicule(), nombreJours, offre);
            }
        } else {
            reporter.putTarif("Aucun véhicule dans cette agence.\n");
        }

        reporter.putTarif("Total des tarifs pour " + nombreJours + " jours (Offre: " + offre + ") : " + total + " DT\n");

        return reporter.getString();
    }

    @Override
    @Transactional
    public Agence ajouterEmployes(Long idAgence, List<Employee> employes) {
        Agence agence = this.findById(idAgence);

        for (Employee e : employes) {
            agence.addEmploye(e);
            employeeService.create(e);
        }

        agence.setEffectif(agence.getEmployes().size());
        return this.update(idAgence, agence);
    }

    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = agenceRepository.findByNom(nom);

        if (agences.isEmpty()) {
            throw new ResourceNotFoundException("Agence", "nom", nom);
        }
        if (agences.size() > 1) {
            throw new MultipleResultsException("Agence", "nom", nom);
        }

        return agences.get(0);
    }

    @Override
    public List<Agence> findByAdresseContaining(String motCle) {
        return agenceRepository.findByAdresseContaining(motCle);
    }

    @Override
    public List<AgenceVehiculeCountDTO> findAgencesWithVehiculeCount() {
        return agenceRepository.findAgencesWithVehiculeCount();
    }

    @Override
    @Scheduled(fixedRate= 15000)
    @ReportBehavior(type = ReportType.LOGGER)
    public void checkEffectif() {
        // 1. Récupérer les statistiques de toutes les agences
        List<AgenceVehiculeCountDTO> stats = agenceRepository.findAgencesWithVehiculeCount();

        // 2. Créer le reporter (qui va logger car on a mis @ReportBehavior(type = LOGGER))
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);

        reporter.putHeader("=== CONTROLE D'EFFECTIF ===");
        reporter.putHeader("Date : " + LocalDateTime.now(ZoneId.of("Africa/Tunis")));
        reporter.putHeader("--------------------------");

        // 3. Parcourir les stats et comparer
        boolean incoherenceTrouvee = false;
        for (AgenceVehiculeCountDTO stat : stats) {
            if (stat.getEffectif() == null || stat.getEffectif().longValue() != stat.getNbEmployes()) {
                // On considère qu'il y a une incohérence si effectif est null
                // OU si effectif ne correspond pas au nombre réel
                reporter.putEffectif("INCOHERENCE : L'agence '" + stat.getNomAgence() +
                        "' a un effectif déclaré de " +
                        (stat.getEffectif() == null ? "null" : stat.getEffectif()) +
                        " mais contient " + stat.getNbEmployes() + " employés.");
                incoherenceTrouvee = true;
            }
        }

        if (!incoherenceTrouvee) {
            reporter.putEffectif("Aucune incohérence détectée.");
        }

        reporter.putEffectif("--- Fin du contrôle ---");
    }
}