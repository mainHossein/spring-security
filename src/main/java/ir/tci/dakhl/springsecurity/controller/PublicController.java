package ir.tci.dakhl.springsecurity.controller;

import ir.tci.dakhl.springsecurity.database.User;
import ir.tci.dakhl.springsecurity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class PublicController {
    private final UserService userService;
    @GetMapping("/ping")
    public String ping() {
        return "pong!";
    }

    @PostMapping("/user")
    public ResponseEntity<User> createUser(@RequestParam String username,
                                           @RequestParam String password,
                                           @RequestParam String role) {
        return new ResponseEntity<>(userService.register(username, password, role), HttpStatus.CREATED);
    }
}
