package EMS.controller;

import EMS.Service.LeaveApplicationService;
import EMS.entity.LeaveApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
@CrossOrigin
public class LeaveApplicationController {

    @Autowired
    LeaveApplicationService service;

    @PostMapping("/applyleave")
    public String applyforleave(@RequestBody LeaveApplication leave) {
        return service.applyforleave(leave);
    }

    @GetMapping("/allleave")
    public List<LeaveApplication>findallleaves() {
        return service.findallleaves();
    }

    @DeleteMapping("/canceledleave")
    public String canceledleave(@RequestParam int leaveid) {
        return service.canceledleave(leaveid);
    }

    @PutMapping("/updateleave")
    public String updateleave( @RequestParam int leaveid ,@RequestBody LeaveApplication leave) {
        return service.updateleave(leaveid,leave);
    }

    @PutMapping("/updateleavestatus")
    public String updateleavestatus(@RequestParam int leaveid , @RequestParam String action) {
        return service.updateleavestatus(leaveid, action);
    }

    @GetMapping("/findleavesbyempid")
    public List<LeaveApplication>findleavesbyenpid(@RequestParam int empid) {
        return service.findleavebyempid(empid);
    }

    @GetMapping("/leavetoday")
    public long countleavetoday() {
        return service.countLeavesToday();
    }

    @GetMapping("/pandingleaves")
    public Long countpandingleaves() {
        return service.countPendingLeaves();
    }

}
