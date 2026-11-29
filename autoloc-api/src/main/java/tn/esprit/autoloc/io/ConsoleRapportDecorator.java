package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired; // IMPORT AJOUTÉ
//import org.springframework.stereotype.Autowired;

@Slf4j

public class ConsoleRapportDecorator implements IRapport {

    private final IRapport rapport; // Ajout de 'final' (bonne pratique)

    // On garde uniquement ce constructeur avec @Autowired
    @Autowired
    public ConsoleRapportDecorator(IRapport rapport) {
        this.rapport = rapport;
    }

    @Override
    public String genererRapport() {
        if (rapport == null) {
            return "";
        }
        String contenu = rapport.genererRapport();

        log.info("=== AFFICHAGE CONSOLE DU RAPPORT ===");
        log.info("{}", contenu);
        log.info("====================================");

        return contenu;
    }
}