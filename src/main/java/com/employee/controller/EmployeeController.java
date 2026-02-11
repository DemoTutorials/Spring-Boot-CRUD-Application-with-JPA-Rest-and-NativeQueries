package com.employee.controller;

import com.employee.dto.EmployeeRequestDTO;
import com.employee.dto.EmployeeResponseDTO;
import com.employee.enums.BloodGroup;
import com.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> save(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(employeeRequestDTO));
    }

    // GET ALL Employees
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAll());
    }

    // GET By ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getById(id));
    }

    // UPDATE By ID
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id,@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.update(id,employeeRequestDTO));
    }

    // DELETE By ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Specific Fields Update By ID
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> patchUpdate(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.patchUpdate(id,updates));
    }

    @GetMapping("/jpql/byName")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameJPQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameJPQL(name));
    }

    @GetMapping("/jpql/byNameAndEmail")
    public ResponseEntity<EmployeeResponseDTO> getByEmpNameAndEmpEmailJPQL(@RequestParam String name, @RequestParam String email){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameAndEmpEmailJPQL(name,email));
    }

    @GetMapping("/jpql/byNameOrEmail")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameOrEmpEmailJPQL(@RequestParam String name, @RequestParam String email){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameOrEmpEmailJPQL(name,email));
    }

    @GetMapping("/jpql/byNameIgnoreCase")
    public ResponseEntity<List<EmployeeResponseDTO>> byNameIgnoreCase(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.byNameIgnoreCase(name));
    }

    @GetMapping("/jpql/byNameContaining")
    public ResponseEntity<List<EmployeeResponseDTO>> byNameContaining(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.byNameContaining(name));
    }

    @GetMapping("/jpql/byNameLike")
    public ResponseEntity<List<EmployeeResponseDTO>> byNameLike(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.byNameLike(name));
    }

    @GetMapping("/jpql/getAllByOrderByNameDESC")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllByOrderByEmpNameDescJPQL(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAllByOrderByEmpNameDescJPQL());
    }

    @GetMapping("/jpql/getFirst3ByOrderByBirthDateDESC")
    public ResponseEntity<List<EmployeeResponseDTO>> getFirst3ByOrderByBirthDateDESCJPQL(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getFirst3ByOrderByBirthDateDESC());
    }

    @GetMapping("/jpql/getDistinctBloodGroups")
    public ResponseEntity<List<BloodGroup>> getDistinctBloodGroupsJPQL(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getDistinctBloodGroupsJPQL());
    }

    @GetMapping("/jpql/getBirthDateBefore")
    public ResponseEntity<List<EmployeeResponseDTO>> getBirthDateBeforeJPQL(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getBirthDateBeforeJPQL(localDate));
    }

    @GetMapping("/jpql/getBirthDateAfter")
    public ResponseEntity<List<EmployeeResponseDTO>> getBirthDateAfterJPQL(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getBirthDateAfterJPQL(localDate));
    }

    @GetMapping("/jpql/getBirthDateBetween")
    public ResponseEntity<List<EmployeeResponseDTO>> getBirthDateBetweenJPQL(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getBirthDateBetweenJPQL(startDate,endDate));
    }

    @GetMapping("/jpql/byNameIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameInJPQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameInJPQL(name));
    }

    @GetMapping("/jpql/byNameNotIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameNotInJPQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameNotInJPQL(name));
    }

    @GetMapping("/jpql/byBirthDateIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByBirthDateInJPQL(@RequestParam String localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByBirthDateInJPQL(localDate));
    }

    @GetMapping("/jpql/byBirthDateNotIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByBirthDateNotInJPQL(@RequestParam String localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByBirthDateNotInJPQL(localDate));
    }

    @GetMapping("/jpql/ComplexBySalaryAndBloodGroupOrBirthDate")
    public ResponseEntity<List<EmployeeResponseDTO>> getComplexBySalaryAndBloodGroupOrBirthDateJPQL(@RequestParam BigDecimal salary, @RequestParam  BloodGroup bloodGroup, @RequestParam  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getComplexBySalaryAndBloodGroupOrBirthDateJPQL(salary,bloodGroup,localDate));
    }

    @GetMapping("/native-sql/byName")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameNativeSQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameNativeSQL(name));
    }

    @GetMapping("/native-sql/byNameAndEmail")
    public ResponseEntity<EmployeeResponseDTO> getByEmpNameAndEmpEmailNativeSQL(@RequestParam String name, @RequestParam String email){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameAndEmpEmailNativeSQL(name,email));
    }

    @GetMapping("/native-sql/byNameOrEmail")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameOrEmpEmailNativeSQL(@RequestParam String name, @RequestParam String email){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameOrEmpEmailNativeSQL(name,email));
    }

    @GetMapping("/native-sql/byNameIgnoreCase")
    public ResponseEntity<List<EmployeeResponseDTO>> byNameIgnoreCaseNativeSQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.byNameIgnoreCaseNativeSQL(name));
    }

    @GetMapping("/native-sql/byNameContaining")
    public ResponseEntity<List<EmployeeResponseDTO>> byNameContainingNativeSQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.byNameContainingNativeSQL(name));
    }

    @GetMapping("/native-sql/byNameLike")
    public ResponseEntity<List<EmployeeResponseDTO>> byNameLikeNativeSQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.byNameLikeNativeSQL(name));
    }

    @GetMapping("/native-sql/getAllByOrderByNameDESC")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllByOrderByEmpNameDescNativeSQL(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAllByOrderByEmpNameDescNativeSQL());
    }

    @GetMapping("/native-sql/getFirst3ByOrderByBirthDateDESC")
    public ResponseEntity<List<EmployeeResponseDTO>> getFirst3ByOrderByBirthDateDESCNativeSQL(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getFirst3ByOrderByBirthDateDESCNativeSQL());
    }

    @GetMapping("/native-sql/getBirthDateBefore")
    public ResponseEntity<List<EmployeeResponseDTO>> getBirthDateBeforeNativeSQL(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getBirthDateBeforeNativeSQL(localDate));
    }

    @GetMapping("/native-sql/getBirthDateAfter")
    public ResponseEntity<List<EmployeeResponseDTO>> getBirthDateAfterNativeSQL(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getBirthDateAfterNativeSQL(localDate));
    }

    @GetMapping("/native-sql/getBirthDateBetween")
    public ResponseEntity<List<EmployeeResponseDTO>> getBirthDateBetweenNativeSQL(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getBirthDateBetweenNativeSQL(startDate,endDate));
    }

    @GetMapping("/native-sql/getDistinctBloodGroups")
    public ResponseEntity<List<BloodGroup>> getDistinctBloodGroupsNativeSQL(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getDistinctBloodGroupsNativeSQL());
    }

    @GetMapping("/native-sql/byNameIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameInNativeSQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameInNativeSQL(name));
    }

    @GetMapping("/native-sql/byNameNotIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByEmpNameNotInNativeSQL(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByEmpNameNotInNativeSQL(name));
    }

    @GetMapping("/native-sql/byBirthDateIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByBirthDateInNativeSQL(@RequestParam String localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByBirthDateInNativeSQL(localDate));
    }

    @GetMapping("/native-sql/byBirthDateNotIn")
    public ResponseEntity<List<EmployeeResponseDTO>> getByBirthDateNotInNativeSQL(@RequestParam String localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getByBirthDateNotInNativeSQL(localDate));
    }

    @GetMapping("/native-sql/ComplexBySalaryAndBloodGroupOrBirthDate")
    public ResponseEntity<List<EmployeeResponseDTO>> getComplexBySalaryAndBloodGroupOrBirthDateNativeSQL(@RequestParam BigDecimal salary, @RequestParam  BloodGroup bloodGroup, @RequestParam  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate localDate){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getComplexBySalaryAndBloodGroupOrBirthDateNativeSQL(salary,bloodGroup,localDate));
    }
}
