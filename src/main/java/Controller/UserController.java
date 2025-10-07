package Controller;

import Model.User;
import Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api")
@RestController
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/createUser")
    public User create(@RequestBody User user){
        return userService.createUser(user);
    }

    @GetMapping("/readUser")
    public List<User> Read(){
        return userService.readUser();
    }

    @PutMapping("/updateUser")
    public void update(@RequestBody User user){
        userService.updateUser(user);
    }

    @DeleteMapping("/deleteUser/{id}")
    public void delete(@PathVariable long id){
         userService.deleteUser(id);
        }

}

