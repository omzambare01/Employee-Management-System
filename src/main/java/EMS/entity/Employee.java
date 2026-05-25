package EMS.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int empid;

    //Personal Info
    String firstname;
    String middlename;
    String lastname;
    String email;
    long contactno;
    String gender;
    LocalDate dob;	//yyyy-mm-dd
    String caddress;



    Long adharno;
    String panno;
    String edu;
    String profile;

    //Work Information

    int exp;
    double salary;
    String designation;
    String department;
    String reportingmanager;
    String worklocation;
    String status;
    LocalDate joiningdate;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("employee")
    List<LeaveApplication> leavelist=new ArrayList<>();
}
