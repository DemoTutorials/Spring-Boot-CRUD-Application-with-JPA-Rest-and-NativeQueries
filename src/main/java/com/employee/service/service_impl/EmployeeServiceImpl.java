package com.employee.service.service_impl;

import com.employee.dto.EmployeeRequestDTO;
import com.employee.dto.EmployeeResponseDTO;
import com.employee.entity.Employee;
import com.employee.enums.BloodGroup;
import com.employee.exception.custom_exception.EmployeeAlreadyExistsException;
import com.employee.exception.custom_exception.EmployeeNotFoundException;
import com.employee.repository.EmployeeRepository;
import com.employee.service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private static final String EMPLOYEE_NOT_FOUND_MSG = "Employee Not Found with ID: ";
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeResponseDTO create(EmployeeRequestDTO employeeRequestDTO) {

        boolean exists = employeeRepository.existsByEmpEmailOrContactNoAndIsDeletedFalse(employeeRequestDTO.getEmpEmail(),employeeRequestDTO.getContactNo());
        if(exists){
            throw new EmployeeAlreadyExistsException("An employee already exists with the provided Email ID:- "+employeeRequestDTO.getEmpEmail()+" or Contact No.:-" +employeeRequestDTO.getContactNo());
        }
        Employee employee = modelMapper.map(employeeRequestDTO, Employee.class);
        Employee savedEmployee = employeeRepository.save(employee);
        return modelMapper.map(savedEmployee, EmployeeResponseDTO.class);
    }

    @Override
    public List<EmployeeResponseDTO> getAll() {
        List<Employee> employees = employeeRepository.findAllByIsDeletedFalse();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public EmployeeResponseDTO getById(Long id) {
        Employee employee = employeeRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new EmployeeNotFoundException(EMPLOYEE_NOT_FOUND_MSG + id));
        return modelMapper.map(employee, EmployeeResponseDTO.class);
    }

    @Override
    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO employeeRequestDTO) {
        Employee employee = employeeRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new EmployeeNotFoundException(EMPLOYEE_NOT_FOUND_MSG + id));
        modelMapper.map(employeeRequestDTO,employee);
        Employee updatedEmployee = employeeRepository.save(employee);
        return modelMapper.map(updatedEmployee, EmployeeResponseDTO.class);
    }

    @Override
    public void delete(Long id) {
        Employee employee = employeeRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new EmployeeNotFoundException(EMPLOYEE_NOT_FOUND_MSG + id));
        employee.setIsActive(false);
        employee.setIsDeleted(true);
        employeeRepository.save(employee);
    }

    @Override
    public EmployeeResponseDTO patchUpdate(Long id, Map<String, Object> updates) {
        Employee employee = employeeRepository.findByIdAndIsDeletedFalse(id).orElseThrow(() -> new EmployeeNotFoundException(EMPLOYEE_NOT_FOUND_MSG + id));
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        updates.forEach((field,value)->{
            try {
                updateField(employee, field, value, dateFormatter);
            } catch (IllegalArgumentException e) {
                throw e;                    // rethrow known validation errors
            } catch (Exception e) {
                throw new IllegalArgumentException("Failed to update field '" + field + "': " + e.getMessage(), e);
            }
        });
        Employee updatedEmployee = employeeRepository.save(employee);
        return modelMapper.map(updatedEmployee, EmployeeResponseDTO.class);
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameJPQL(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameJPQL(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public EmployeeResponseDTO getByEmpNameAndEmpEmailJPQL(String name, String email) {
        Employee employee = employeeRepository.findByEmpNameAndEmpEmailJPQL(name, email);
        return modelMapper.map(employee,EmployeeResponseDTO.class);
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameOrEmpEmailJPQL(String name, String email) {
        List<Employee> employees = employeeRepository.findByEmpNameOrEmpEmail(name, email);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> byNameIgnoreCase(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameIgnoreCase(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> byNameContaining(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameContaining(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> byNameLike(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameLike(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getAllByOrderByEmpNameDescJPQL() {
        List<Employee> employees = employeeRepository.findAllByOrderByEmpNameDescJPQL();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getFirst3ByOrderByBirthDateDESC() {
        List<Employee> employees = employeeRepository.findFirst3ByOrderByBirthDateDesc();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<BloodGroup> getDistinctBloodGroupsJPQL() {
        List<BloodGroup> employees = employeeRepository.findDistinctBloodGroupsJPQL();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, BloodGroup.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getBirthDateBeforeJPQL(LocalDate localDate) {
        List<Employee> employees = employeeRepository.findByBirthDateBeforeJPQL(localDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getBirthDateAfterJPQL(LocalDate localDate) {
        List<Employee> employees = employeeRepository.findByBirthDateAfterJPQL(localDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getBirthDateBetweenJPQL(LocalDate startDate, LocalDate endDate) {
        List<Employee> employees = employeeRepository.findByBirthDateBetweenJPQL(startDate,endDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameInJPQL(String name) {
        List<String> names = Arrays.asList(name.split(",")).stream().toList();
        List<Employee> employees = employeeRepository.findByEmpNameInJPQL(names);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameNotInJPQL(String name) {
        List<String> names = Arrays.asList(name.split(",")).stream().toList();
        List<Employee> employees = employeeRepository.findByEmpNameNotInJPQL(names);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByBirthDateInJPQL(String localDate) {
        List<LocalDate> dates = Arrays.stream(localDate.split(",")).map(LocalDate::parse).toList();
        List<Employee> employees =  employeeRepository.findByBirthDateInJPQL(dates);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByBirthDateNotInJPQL(String localDate) {
        List<LocalDate> dates = Arrays.stream(localDate.split(",")).map(LocalDate::parse).toList();
        List<Employee> employees =  employeeRepository.findByBirthDateNotInJPQL(dates);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getComplexBySalaryAndBloodGroupOrBirthDateJPQL(BigDecimal salary, BloodGroup bloodGroup, LocalDate localDate) {
        List<Employee> employees =  employeeRepository.findComplexBySalaryAndBloodGroupOrBirthDateJPQL(salary,bloodGroup,localDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getComplexBySalaryAndBloodGroupOrBirthDateNativeSQL(BigDecimal salary, BloodGroup bloodGroup, LocalDate localDate) {
        String bloodGroupName = bloodGroup.name();
        List<Employee> employees =  employeeRepository.findComplexBySalaryAndBloodGroupOrBirthDateNativeSQL(salary,bloodGroupName,localDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameInNativeSQL(String name) {
        List<String> names = Arrays.asList(name.split(",")).stream().toList();
        List<Employee> employees = employeeRepository.findByEmpNameInNativeSQL(names);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameNotInNativeSQL(String name) {
        List<String> names = Arrays.asList(name.split(",")).stream().toList();
        List<Employee> employees = employeeRepository.findByEmpNameNotInNativeSQL(names);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByBirthDateInNativeSQL(String localDate) {
        List<LocalDate> dates = Arrays.stream(localDate.split(",")).map(LocalDate::parse).toList();
        List<Employee> employees =  employeeRepository.findByBirthDateInNativeSQL(dates);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByBirthDateNotInNativeSQL(String localDate) {
        List<LocalDate> dates = Arrays.stream(localDate.split(",")).map(LocalDate::parse).toList();
        List<Employee> employees =  employeeRepository.findByBirthDateNotInNativeSQL(dates);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameNativeSQL(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameNativeSQL(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public EmployeeResponseDTO getByEmpNameAndEmpEmailNativeSQL(String name, String email) {
        Employee employee = employeeRepository.findByEmpNameAndEmpEmailNativeSQL(name, email);
        return modelMapper.map(employee,EmployeeResponseDTO.class);
    }

    @Override
    public List<EmployeeResponseDTO> getByEmpNameOrEmpEmailNativeSQL(String name, String email) {
        List<Employee> employees = employeeRepository.findByEmpNameOrEmpEmailNativeSQL(name, email);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> byNameIgnoreCaseNativeSQL(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameIgnoreCaseNativeSQL(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> byNameContainingNativeSQL(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameContainingNativeSQL(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> byNameLikeNativeSQL(String name) {
        List<Employee> employees = employeeRepository.findByEmpNameLikeNativeSQL(name);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getAllByOrderByEmpNameDescNativeSQL() {
        List<Employee> employees = employeeRepository.findAllByOrderByEmpNameDescNativeSQL();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getFirst3ByOrderByBirthDateDESCNativeSQL() {
        List<Employee> employees = employeeRepository.findFirst3ByOrderByBirthDateDESCNativeSQL();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getBirthDateBeforeNativeSQL(LocalDate localDate) {
        List<Employee> employees = employeeRepository.findByBirthDateBeforeNativeSQL(localDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getBirthDateAfterNativeSQL(LocalDate localDate) {
        List<Employee> employees = employeeRepository.findByBirthDateAfterNativeSQL(localDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<EmployeeResponseDTO> getBirthDateBetweenNativeSQL(LocalDate startDate, LocalDate endDate) {
        List<Employee> employees = employeeRepository.findByBirthDateBetweenNativeSQL(startDate,endDate);
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, EmployeeResponseDTO.class)).toList();
    }

    @Override
    public List<BloodGroup> getDistinctBloodGroupsNativeSQL() {
        List<BloodGroup> employees = employeeRepository.findDistinctBloodGroupsNativeSQL();
        if(employees.isEmpty()){
            throw new EmployeeNotFoundException("Employees Not Found!...");
        }
        return employees.stream().map(employee -> modelMapper.map(employee, BloodGroup.class)).toList();
    }

    private void updateField(Employee employee, String field, Object value, DateTimeFormatter fmt) {
        switch (field) {
            case "empName" -> employee.setEmpName((String) value);
            case "empEmail" -> employee.setEmpEmail((String) value);
            case "contactNo" -> employee.setContactNo((String) value);
            case "address" -> employee.setAddress((String) value);

            case "salary"     -> setSalary(employee, value);
            case "birthDate"  -> setBirthDate(employee, value, fmt);
            case "bloodGroup" -> setBloodGroup(employee, value);

            default -> throw new IllegalArgumentException("Field is not supported: " + field);
        }
    }

    private void setSalary(Employee employee, Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Salary cannot be null");
        }

        if (value instanceof Number num) {
            employee.setSalary(BigDecimal.valueOf(num.doubleValue()));
            return;
        }

        if (value instanceof String str) {
            try {
                employee.setSalary(new BigDecimal(str.trim()));
                return;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid salary format: " + str);
            }
        }

        throw new IllegalArgumentException("Salary must be number or numeric string, got: " + value.getClass().getSimpleName());
    }

    private void setBirthDate(Employee employee, Object value, DateTimeFormatter fmt) {
        if (value instanceof String str) {
            try {
                employee.setBirthDate(LocalDate.parse(str.trim(), fmt));
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid birthDate format. Expected dd-MMM-yyyy, got: " + str);
            }
        } else {
            throw new IllegalArgumentException("birthDate must be a string in format dd-MMM-yyyy");
        }
    }

    private void setBloodGroup(Employee employee, Object value) {
        if (value instanceof BloodGroup bg) {
            employee.setBloodGroup(bg);
        } else if (value instanceof String str) {
            employee.setBloodGroup(BloodGroup.fromString(str.trim()));
        } else {
            throw new IllegalArgumentException(
                    "bloodGroup must be BloodGroup enum or valid string, got: " +
                            (value != null ? value.getClass().getSimpleName() : "null")
            );
        }
    }
}
