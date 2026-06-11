package jobportal.controller;

import jobportal.dto.ProfileUpdateRequest;
import jobportal.entity.User;
import jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/api/profile")
    public User getProfile() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }
    @PutMapping("/api/profile")
    public String updateProfile(
            @RequestBody ProfileUpdateRequest request) {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        user.setName(request.getName());
        user.setSkills(request.getSkills());

        userRepository.save(user);

        return "Profile Updated Successfully";
    }
}