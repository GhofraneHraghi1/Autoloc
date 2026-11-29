package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeeDTO;
import tn.esprit.autoloc.web.dto.EmployeeMapper;

import java.util.List;

@Tag(name = "Employes", description = "Gestion des employés")
@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;
    private final EmployeeMapper employeeMapper;

    @Operation(summary = "Lister les employés")
    @GetMapping
    public List<EmployeeDTO> findAll() {
        return employeeMapper.toDtoList(employeService.findAll());
    }

    @Operation(summary = "Consulter un employé")
    @GetMapping("/{id}")
    public EmployeeDTO findById(@PathVariable Long id) {
        return employeeMapper.toDto(employeService.findById(id));
    }

    @Operation(summary = "Créer un employé")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeDTO create(@Valid @RequestBody EmployeeDTO employeeDTO) {
        return employeeMapper.toDto(employeService.create(employeeMapper.fromDto(employeeDTO)));
    }

    @Operation(summary = "Modifier un employé")
    @PutMapping("/{id}")
    public EmployeeDTO update(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employeeDTO) {
        return employeeMapper.toDto(employeService.update(id, employeeMapper.fromDto(employeeDTO)));
    }

    @Operation(summary = "Supprimer un employé")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        employeService.deleteById(id);
    }
}