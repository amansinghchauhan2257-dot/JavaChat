
package com.example.JavaChat.service;
import com.example.JavaChat.exception.EmailAlreadyExistsException;
import com.example.JavaChat.exception.InvalidCredentialsException;
import com.example.JavaChat.dto.LoginRequest;
import com.example.JavaChat.dto.UserResponse;
import com.example.JavaChat.dto.RegisterRequest;
import com.example.JavaChat.entity.User;
import com.example.JavaChat.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public UserResponse registerUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email already registered"
            );
        }
        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        String hashedPassword =
                passwordEncoder.encode(request.getPassword());

        user.setPassword(hashedPassword);

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }

    public UserResponse loginUser(LoginRequest request) {

        // Find the user using their email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->  new InvalidCredentialsException("Invalid email or password"));

        // Verify the entered password against the stored hash
        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        // Return user details without exposing the password hash
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }


}
