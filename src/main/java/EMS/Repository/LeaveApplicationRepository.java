package EMS.Repository;

import EMS.entity.Employee;
import EMS.entity.LeaveApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication , Integer> {

    @Query(value = "select * from leave_application where employee_id=:empid",nativeQuery = true)
    public List<LeaveApplication> findleavesByEmpid(int empid);

//    public List<LeaveApplication> findByEmployee(Employee employee);

    public Long countBy(String status);

    // Native query to count pending approvals
    @Query(value = "SELECT COUNT(*) FROM leave_application WHERE status = 'Pending'", nativeQuery = true)
    public Long countPendingLeaves();

    // Native query to count employees on leave today
    @Query(value = "SELECT COUNT(*) FROM leave_application WHERE status = 'Approved' AND CURDATE() BETWEEN fromdate AND todate", nativeQuery = true)
    public Long countLeavesToday();
}
