package EMS.Service;

import EMS.Repository.LeaveApplicationRepository;
import EMS.entity.LeaveApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveApplicationService {

    @Autowired
    LeaveApplicationRepository repository;

    public String applyforleave(LeaveApplication leave) {
        leave.setStatus("Pending");
        repository.save(leave);
        return "Leave Application Submitted Successfully";
    }

    public List<LeaveApplication> findallleaves() {
        return repository.findAll();
    }

    public String canceledleave(int leaveid) {
        LeaveApplication existingleave = repository.findById(leaveid).orElse(null);
        if (existingleave != null) {
            repository.deleteById(leaveid);
            return "Leave Application Canceled Successfully";
        } else {
            return "No Matching Record Found For This LeaveId";
        }
    }

    public String updateleave(int leaveid , LeaveApplication newleave){
        LeaveApplication existingleave = repository.findById(leaveid).orElse(null);
//        if (existingleave == null){
//            return "No Matching Record Found For This LeaveId";
//        }
        if (existingleave != null) {
            existingleave.setTodate(newleave.getTodate());
            existingleave.setFromdate(newleave.getFromdate());
            existingleave.setReason(newleave.getReason());
            repository.save(existingleave);
            return "Leave Application Updated Successfully";
        } else {
            return "No Matching Record Found For This LeaveId";
        }
    }
    public String updateleavestatus(int leaveid , String action){
        LeaveApplication existingleave = repository.findById(leaveid).orElse(null);
        if (existingleave!=null){
            existingleave.setStatus(action);
            repository.save(existingleave);
            return "Leave Application Status Updated Successfully";
        } else {
            return "No Matching Record Found For This LeaveId";
        }
    }

    public List<LeaveApplication> findleavebyempid(int empid) {
        return repository.findleavesByEmpid(empid);
    }

    public Long countLeavesToday() {
        return repository.countLeavesToday();
    }

    public Long countPendingLeaves() {
        return repository.countPendingLeaves();
    }
}
