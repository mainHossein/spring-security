package ir.tci.dakhl.springsecurity.service;

import ir.tci.dakhl.springsecurity.database.Role;
import ir.tci.dakhl.springsecurity.database.User;
import ir.tci.dakhl.springsecurity.database.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(String username, String password, String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.valueOf(role));
        return userRepository.save(user);
    }
}
