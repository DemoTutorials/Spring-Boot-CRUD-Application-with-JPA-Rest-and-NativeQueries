package com.employee.service;

import com.employee.dto.EmployeeRequestDTO;
import com.employee.dto.EmployeeResponseDTO;
import com.employee.enums.BloodGroup;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface EmployeeService {
    EmployeeResponseDTO create(EmployeeRequestDTO employeeRequestDTO);

    List<EmployeeResponseDTO> getAll();

    EmployeeResponseDTO getById(Long id);

    EmployeeResponseDTO update(Long id, EmployeeRequestDTO employeeRequestDTO);

    void delete(Long id);

    EmployeeResponseDTO patchUpdate(Long id, Map<String, Object> updates);

    List<EmployeeResponseDTO> getByEmpNameJPQL(String name);

    EmployeeResponseDTO getByEmpNameAndEmpEmailJPQL(String name, String email);

    List<EmployeeResponseDTO> getByEmpNameOrEmpEmailJPQL(String name, String email);

    List<EmployeeResponseDTO> byNameIgnoreCase(String name);

    List<EmployeeResponseDTO> byNameContaining(String name);

    List<EmployeeResponseDTO> byNameLike(String name);

    List<EmployeeResponseDTO> getAllByOrderByEmpNameDescJPQL();

    List<EmployeeResponseDTO> getFirst3ByOrderByBirthDateDESC();

    List<BloodGroup> getDistinctBloodGroupsJPQL();

    List<EmployeeResponseDTO> getBirthDateBeforeJPQL(LocalDate localDate);

    List<EmployeeResponseDTO> getBirthDateAfterJPQL(LocalDate localDate);

    List<EmployeeResponseDTO> getBirthDateBetweenJPQL(LocalDate startDate, LocalDate endDate);

    List<EmployeeResponseDTO> getByEmpNameNativeSQL(String name);

    EmployeeResponseDTO getByEmpNameAndEmpEmailNativeSQL(String name, String email);

    List<EmployeeResponseDTO> getByEmpNameOrEmpEmailNativeSQL(String name, String email);

    List<EmployeeResponseDTO> byNameIgnoreCaseNativeSQL(String name);

    List<EmployeeResponseDTO> byNameContainingNativeSQL(String name);

    List<EmployeeResponseDTO> byNameLikeNativeSQL(String name);

    List<EmployeeResponseDTO> getAllByOrderByEmpNameDescNativeSQL();

    List<EmployeeResponseDTO> getFirst3ByOrderByBirthDateDESCNativeSQL();

    List<EmployeeResponseDTO> getBirthDateBeforeNativeSQL(LocalDate localDate);

    List<EmployeeResponseDTO> getBirthDateAfterNativeSQL(LocalDate localDate);

    List<EmployeeResponseDTO> getBirthDateBetweenNativeSQL(LocalDate startDate, LocalDate endDate);

    List<BloodGroup> getDistinctBloodGroupsNativeSQL();

    List<EmployeeResponseDTO> getByEmpNameInJPQL(String name);

    List<EmployeeResponseDTO> getByEmpNameNotInJPQL(String name);

    List<EmployeeResponseDTO> getByBirthDateInJPQL(String localDate);

    List<EmployeeResponseDTO> getByBirthDateNotInJPQL(String localDate);

    List<EmployeeResponseDTO> getByEmpNameInNativeSQL(String name);

    List<EmployeeResponseDTO> getByEmpNameNotInNativeSQL(String name);

    List<EmployeeResponseDTO> getByBirthDateInNativeSQL(String localDate);

    List<EmployeeResponseDTO> getByBirthDateNotInNativeSQL(String localDate);

    List<EmployeeResponseDTO> getComplexBySalaryAndBloodGroupOrBirthDateJPQL(BigDecimal salary, BloodGroup bloodGroup, LocalDate localDate);

    List<EmployeeResponseDTO> getComplexBySalaryAndBloodGroupOrBirthDateNativeSQL(BigDecimal salary, BloodGroup bloodGroup, LocalDate localDate);
}
