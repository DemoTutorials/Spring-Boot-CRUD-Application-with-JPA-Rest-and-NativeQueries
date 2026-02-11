package com.employee.repository;

import com.employee.entity.Employee;
import com.employee.enums.BloodGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    boolean existsByEmpEmailOrContactNoAndIsDeletedFalse(String empEmail, String contactNo);

    List<Employee> findAllByIsDeletedFalse();

    Optional<Employee> findByIdAndIsDeletedFalse(Long id);

    @Query("SELECT e From Employee e WHERE e.empName=:name AND e.isDeleted=false")
    List<Employee> findByEmpNameJPQL(@Param("name") String name);

    @Query("SELECT e From Employee e WHERE e.empName=:name AND e.empEmail=:email AND e.isDeleted=false")
    Employee findByEmpNameAndEmpEmailJPQL(String name, String email);

    @Query("SELECT e From Employee e WHERE e.empName=:empname OR e.empEmail=:empemail AND e.isDeleted=false")
    List<Employee> findByEmpNameOrEmpEmail(@Param("empname") String name, @Param("empemail") String email);

    @Query("SELECT e From Employee e WHERE LOWER(e.empName)=LOWER(:name) AND e.isDeleted=false")
    List<Employee> findByEmpNameIgnoreCase(@Param("name") String name);

    @Query("SELECT e From Employee e WHERE e.empName LIKE %:name% AND e.isDeleted=false")
    List<Employee> findByEmpNameContaining(@Param("name") String name);

    @Query("SELECT e From Employee e where e.empName LIKE :name AND e.isDeleted=false")
    List<Employee> findByEmpNameLike(@Param("name") String name);

    @Query("SELECT e From Employee e WHERE e.isDeleted=false ORDER BY e.empName DESC")
    List<Employee> findAllByOrderByEmpNameDescJPQL();

    @Query("SELECT e From Employee e WHERE e.isDeleted=false ORDER BY e.birthDate DESC LIMIT 3")
    List<Employee> findFirst3ByOrderByBirthDateDesc();

    @Query("SELECT DISTINCT e.bloodGroup From Employee e WHERE e.isDeleted=false")
    List<BloodGroup> findDistinctBloodGroupsJPQL();

    @Query("SELECT e From Employee e WHERE e.birthDate>:localDate AND e.isDeleted=false")
    List<Employee> findByBirthDateAfterJPQL(@Param("localDate") LocalDate localDate);

    @Query("SELECT e From Employee e WHERE e.birthDate<:localDate AND e.isDeleted=false")
    List<Employee> findByBirthDateBeforeJPQL(@Param("localDate") LocalDate localDate);

    @Query("SELECT e From Employee e WHERE e.birthDate BETWEEN :startDate AND :endDate AND e.isDeleted=false")
    List<Employee> findByBirthDateBetweenJPQL(@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate);

    @Query(value = "SELECT e FROM Employee e WHERE e.empName IN :name AND e.isDeleted=false",nativeQuery = false)
    List<Employee> findByEmpNameInJPQL(@Param("name") List<String> name);

    @Query("SELECT e From Employee e WHERE e.empName NOT IN :name AND e.isDeleted=false")
    List<Employee> findByEmpNameNotInJPQL(@Param("name") List<String> name);

    @Query("SELECT e From Employee e WHERE e.birthDate IN :localDate AND e.isDeleted=false")
    List<Employee> findByBirthDateInJPQL(@Param("localDate") List<LocalDate> localDate);

    @Query("SELECT e From Employee e WHERE e.birthDate NOT IN :localDate AND e.isDeleted=false")
    List<Employee> findByBirthDateNotInJPQL(@Param("localDate") List<LocalDate> localDate);

    @Query(value="SELECT * FROM Employee WHERE NAME=:name AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameNativeSQL(@Param("name") String name);

    @Query(value = "SELECT * FROM Employee WHERE NAME=:name AND EMAIL=:email AND DELETED=false",nativeQuery = true)
    Employee findByEmpNameAndEmpEmailNativeSQL(@Param("name") String name,@Param("email") String email);

    @Query(value = "SELECT * FROM Employee WHERE NAME=:name OR EMAIL=:email AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameOrEmpEmailNativeSQL(@Param("name") String name, @Param("email") String email);

    @Query(value = "SELECT * FROM Employee WHERE LOWER(NAME)=LOWER(:name) AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameIgnoreCaseNativeSQL(@Param("name") String name);

    @Query(value = "SELECT * FROM Employee WHERE NAME LIKE %:name% AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameContainingNativeSQL(@Param("name") String name);

    @Query(value = "SELECT * FROM Employee WHERE NAME LIKE :name AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameLikeNativeSQL(@Param("name") String name);

    @Query(value = "SELECT * FROM Employee WHERE DELETED=false ORDER BY NAME DESC",nativeQuery = true)
    List<Employee> findAllByOrderByEmpNameDescNativeSQL();

    @Query(value = "SELECT * FROM Employee WHERE DELETED=false ORDER BY BIRTH_DATE DESC LIMIT 3",nativeQuery = true)
    List<Employee> findFirst3ByOrderByBirthDateDESCNativeSQL();

    @Query(value = "SELECT * FROM Employee WHERE BIRTH_DATE<:localDate AND DELETED=false",nativeQuery = true)
    List<Employee> findByBirthDateBeforeNativeSQL(@Param("localDate") LocalDate localDate);

    @Query(value = "SELECT * FROM Employee WHERE BIRTH_DATE>:localDate AND DELETED=false",nativeQuery = true)
    List<Employee> findByBirthDateAfterNativeSQL(@Param("localDate") LocalDate localDate);

    @Query(value = "SELECT * FROM Employee WHERE BIRTH_DATE BETWEEN :startDate AND :endDate AND DELETED=false",nativeQuery = true)
    List<Employee> findByBirthDateBetweenNativeSQL(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query(value = "SELECT DISTINCT BLOOD_GROUP FROM Employee WHERE DELETED=false",nativeQuery = true)
    List<BloodGroup> findDistinctBloodGroupsNativeSQL();

    @Query(value = "SELECT * From Employee WHERE NAME IN :name AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameInNativeSQL(@Param("name") List<String> name);

    @Query(value = "SELECT * From Employee WHERE NAME NOT IN :name AND DELETED=false",nativeQuery = true)
    List<Employee> findByEmpNameNotInNativeSQL(@Param("name") List<String> name);

    @Query(value = "SELECT * From Employee WHERE BIRTH_DATE IN :localDate AND DELETED=false",nativeQuery = true)
    List<Employee> findByBirthDateInNativeSQL(@Param("localDate") List<LocalDate> localDate);

    @Query(value = "SELECT * From Employee WHERE BIRTH_DATE NOT IN :localDate AND DELETED=false",nativeQuery = true)
    List<Employee> findByBirthDateNotInNativeSQL(@Param("localDate") List<LocalDate> localDate);

    @Query("SELECT e From Employee e WHERE(e.salary>:salary AND e.bloodGroup=:bloodGroup OR e.birthDate>:localDate) AND e.isDeleted=false ORDER BY e.empName ASC")
    List<Employee> findComplexBySalaryAndBloodGroupOrBirthDateJPQL(@Param("salary") BigDecimal salary, @Param("bloodGroup") BloodGroup bloodGroup, @Param("localDate") LocalDate localDate);

    @Query(value = "SELECT * From Employee WHERE SALARY>:salary AND BLOOD_GROUP=:bloodGroup OR BIRTH_DATE>:localDate AND DELETED=false ORDER BY NAME ASC",nativeQuery = true)
    List<Employee> findComplexBySalaryAndBloodGroupOrBirthDateNativeSQL(@Param("salary") BigDecimal salary, @Param("bloodGroup") String bloodGroup, @Param("localDate") LocalDate localDate);
}
