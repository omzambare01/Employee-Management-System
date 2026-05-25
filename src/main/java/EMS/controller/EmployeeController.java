package EMS.controller;

import EMS.Service.EmployeeService;
import EMS.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping("/addemployee")
    public String addEmployee(@RequestBody Employee employee) {
        return service.addemployee(employee);
    }

    @GetMapping("/getallemp")
    public List<Employee> getAllEmployee() {
        return service.findallEmployeee();
    }

    @DeleteMapping("/deleteEmp")
    public String deleteEmp(@RequestParam int empid) {
        return service.deletebyempid(empid);
    }

    @PutMapping("/updateEmp")
    public String updateEmp(@RequestParam  int empid, @RequestBody Employee newemp) {
        return service.updateEmp(empid, newemp);
    }

    @GetMapping("/ByFirstname")
    public List<Employee> findByFName(@RequestParam String firstname){
        return service.findbyfirstname(firstname);
    }


    @GetMapping("/ByLastname")
    public List<Employee> findByLName(@RequestParam String lastname){
        return service.findbylastname(lastname);
    }

    @GetMapping("/ByDesignation")
    public List<Employee> findByDesignation(@RequestParam String designation){
        return service.findbydesignation(designation);
    }

    @GetMapping("/ByDepartment")
    public List<Employee> findByDepartment(@RequestParam String department){
        return service.findbydepartment(department);
    }

    @GetMapping("/ById")
    public Employee findByempid(@RequestParam int empid) {
        return service.findByEmpid(empid);
    }

    @GetMapping("/count")
    public long countByEmpid() {
        return service.countByEmpid();
    }

    @GetMapping("/countByStatus")
    public long countByStatus(@RequestParam String status) {
        return service.countByStatus(status);
    }

    @GetMapping("/findRecentEmployees")
    public List<Employee> findRecentEmployees() {
        return service.findRecentEmployees();
    }

    @GetMapping("/countByDepartment")
    public long countByDepartment(@RequestParam String department) {
        return service.countByDepartment(department);
    }
}


