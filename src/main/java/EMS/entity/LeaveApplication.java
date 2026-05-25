package EMS.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@NoArgsConstructor
@Data
@Table(name = "leave_application")
public class LeaveApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int leaveid;
    String firstname;
    String lastname;
    LocalDate fromdate;
    LocalDate todate;
    String reason;
    String status = "pending";

    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonIgnoreProperties("leavelist")
    Employee employee;

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

}