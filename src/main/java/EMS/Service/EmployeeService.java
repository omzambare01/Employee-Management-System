package EMS.Service;

import EMS.Repository.EmployeeRepository;
import EMS.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repository;


    public String addemployee(Employee employee){
        repository.save(employee);
        return "Employee Record Added Sucessfully";
    }

    public String deletebyempid(int empid){
        Employee existingemp= repository.findById(empid).orElse(null);
        if (existingemp!=null){
            repository.deleteById(empid);
            return "Employee record Deleted Sucessfully";
        }else {
            return "No Matching Record Found For This EmployeeId";
        }
    }

    public List<Employee> findallEmployeee(){
        return repository.findAll();
    }

    public Employee findByEmpid(int empid){
        return repository.findById(empid).orElse(null);
    }

    public List<Employee> findbydepartment(String department){
        return repository.findByDepartment(department);
    }

    public List<Employee> findbydesignation(String designation){
        return repository.findByDesignation(designation);
    }

    public List<Employee> findbyfirstname(String firstname){
        return repository.findByFirstname(firstname);
    }
    public List<Employee> findbylastname(String lastname){
        return repository.findByLastname(lastname);
    }

    public String updateEmp(int empid,Employee newemp) {

        Employee existingemp=repository.findById(empid).orElse(null);

        if(existingemp==null) {
            return "No matching record found for given emp";
        }

        if(newemp.getFirstname()==null &&
                newemp.getMiddlename()==null &&
                newemp.getLastname()==null &&
                newemp.getEmail()==null &&
                newemp.getDob()==null &&
                newemp.getContactno()==0 &&
                newemp.getGender()==null &&
                newemp.getEdu()==null &&
                newemp.getCaddress()==null &&
                newemp.getAdharno()==0 &&
                newemp.getPanno()==null &&
                newemp.getProfile()==null &&
                newemp.getDepartment()==null &&
                newemp.getDesignation()==null &&
                newemp.getExp()==0 &&
                newemp.getSalary()==0.0 &&
                newemp.getWorklocation()==null &&
                newemp.getReportingmanager()==null &&
                newemp.getStatus()==null &&
                newemp.getJoiningdate()==null
        ) {
            return "No new record added";
        }

        if(newemp.getFirstname()!=null) {
            existingemp.setFirstname(newemp.getFirstname());
        }
        if(newemp.getMiddlename()!=null) {
            existingemp.setMiddlename(newemp.getMiddlename());
        }
        if(newemp.getLastname()!=null) {
            existingemp.setLastname(newemp.getLastname());
        }
        if(newemp.getEmail()!=null) {
            existingemp.setEmail(newemp.getEmail());
        }
        if(newemp.getDob()!=null) {
            existingemp.setDob(newemp.getDob());
        }
        if(newemp.getContactno()!=0) {
            existingemp.setContactno(newemp.getContactno());
        }
        if(newemp.getGender()!=null) {
            existingemp.setGender(newemp.getGender());
        }
        if(newemp.getEdu()!=null) {
            existingemp.setEdu(newemp.getEdu());
        }
        if(newemp.getCaddress()!=null) {
            existingemp.setCaddress(newemp.getCaddress());
        }
        if(newemp.getAdharno()!=0) {
            existingemp.setAdharno(newemp.getAdharno());
        }
        if(newemp.getPanno()!=null) {
            existingemp.setPanno(newemp.getPanno());
        }
        if(newemp.getProfile()!=null) {
            existingemp.setProfile(newemp.getProfile());
        }
        if(newemp.getDepartment()!=null) {
            existingemp.setDepartment(newemp.getDepartment());
        }
        if(newemp.getDesignation()!=null) {
            existingemp.setDesignation(newemp.getDesignation());
        }
        if(newemp.getExp()!=0) {
            existingemp.setExp(newemp.getExp());
        }
        if(newemp.getSalary()!=0.0) {
            existingemp.setSalary(newemp.getSalary());
        }
        if(newemp.getWorklocation()!=null) {
            existingemp.setWorklocation(newemp.getWorklocation());
        }
        if(newemp.getReportingmanager()!=null) {
            existingemp.setReportingmanager(newemp.getReportingmanager());
        }
        if(newemp.getStatus()!=null) {
            existingemp.setStatus(newemp.getStatus());
        }
        if(newemp.getJoiningdate()!=null) {
            existingemp.setJoiningdate(newemp.getJoiningdate());
        }

        repository.save(existingemp);

        return "Employee Record Updated Successfully";


    }

    public long countByEmpid(){
        return repository.count();
    }

    public long countByStatus(String status){
        return repository.countByStatus(status);
    }

    public List<Employee> findRecentEmployees() {
        return repository.findRecentEmployees();
    }

    public long countByDepartment(String department){
        return repository.countByDepartment(department);
    }
}
