package tn.esprit.autoloc.web.dto;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Employee;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-29T12:03:45+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.1 (Oracle Corporation)"
)
@Component
public class EmployeeMapperImpl implements EmployeeMapper {

    @Override
    public EmployeeDTO toDto(Employee employee) {
        if ( employee == null ) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();

        employeeDTO.setNom( employee.getNom() );
        employeeDTO.setPrenom( employee.getPrenom() );
        employeeDTO.setRole( employee.getRole() );

        return employeeDTO;
    }

    @Override
    public Employee fromDto(EmployeeDTO employeeDTO) {
        if ( employeeDTO == null ) {
            return null;
        }

        Employee employee = new Employee();

        employee.setNom( employeeDTO.getNom() );
        employee.setPrenom( employeeDTO.getPrenom() );
        employee.setRole( employeeDTO.getRole() );

        return employee;
    }

    @Override
    public List<EmployeeDTO> toDtoList(List<Employee> employees) {
        if ( employees == null ) {
            return null;
        }

        List<EmployeeDTO> list = new ArrayList<EmployeeDTO>( employees.size() );
        for ( Employee employee : employees ) {
            list.add( toDto( employee ) );
        }

        return list;
    }

    @Override
    public List<Employee> fromDtoList(List<EmployeeDTO> employeeDTOs) {
        if ( employeeDTOs == null ) {
            return null;
        }

        List<Employee> list = new ArrayList<Employee>( employeeDTOs.size() );
        for ( EmployeeDTO employeeDTO : employeeDTOs ) {
            list.add( fromDto( employeeDTO ) );
        }

        return list;
    }
}
