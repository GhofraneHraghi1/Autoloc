package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Employee;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    EmployeeDTO toDto(Employee employee);
    Employee fromDto(EmployeeDTO employeeDTO);
    List<EmployeeDTO> toDtoList(List<Employee> employees);
    List<Employee> fromDtoList(List<EmployeeDTO> employeeDTOs);
}
