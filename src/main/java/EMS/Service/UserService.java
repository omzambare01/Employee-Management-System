package EMS.Service;

import EMS.Repository.UserRepository;
import EMS.dto.UserDTO;
import EMS.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    public String adduser(User user){
        User existinguser= repository.findByUsername(user.getUsername());
        User existingempid = repository.findByEmpid(user.getEmpid());
        if (existingempid != null){
            return "Employee ID Already Exists";
        }else
        if (existinguser!=null){
            return "Username Already Exists";
        }else {
            repository.save(user);
            return "User Record Added Sucessfully";
        }
    }

    public User login(UserDTO userdto){
        User existinguser = repository.findByUsername(userdto.getUsername());
//        User existingpassword = repository.findByPassword(userdto.getPassword());
//        if (existinguser!=null && existinguser.getPassword().equals(userdto.getPassword())){
//            return existinguser;
//        }else {
//            return null;
//        }
        if (existinguser==null){
            return null;
        }else {
//            if (existingpassword==null){
//                return null;
//            }
            if (existinguser.getPassword().equals(userdto.getPassword())){
                return existinguser;
            }else {
                return null;
            }
        }
    }
}
