package EMS.Repository;

import EMS.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository <Employee,Integer> {

    // derivied method for searching opertion
//    search by firstname
    public List<Employee> findByFirstname(String fristname);
//    search by lastname
    public  List<Employee> findByLastname(String lastname);
//    search by designation
    public List<Employee> findByDesignation(String designation);
//    search by department
    public List<Employee> findByDepartment(String department);



//    count by status
    public long countByStatus(String status);

//    show recent employee
@Query(value = "SELECT * FROM employee ORDER BY empid DESC LIMIT 5", nativeQuery = true)
List<Employee> findRecentEmployees();

// count by department
public long countByDepartment(String department);

}
