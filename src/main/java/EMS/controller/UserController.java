package EMS.controller;

import EMS.Service.UserService;
import EMS.dto.UserDTO;
import EMS.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    @Autowired
    UserService service;

    @PostMapping("/registor")
    public String registor(@RequestBody User user) {
        return service.adduser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userdto) {
        User existinguser = service.login(userdto);
//        User existingpassword = service.login(userdto);
        if (existinguser != null) {
            return ResponseEntity.ok(existinguser);
        }else {
//            if (existingpassword==null){
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                        .body("Invalid Password");
//            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid Username or Password");
        }
    }
}
