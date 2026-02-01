package com.jadi.mini_jira.service;

import com.jadi.mini_jira.dto.LoginRequest;
import com.jadi.mini_jira.dto.RegisterRequest;
import com.jadi.mini_jira.entity.ActivityLog;
import com.jadi.mini_jira.entity.Role;
import com.jadi.mini_jira.entity.User;
import com.jadi.mini_jira.enums.ActivityType;
import com.jadi.mini_jira.enums.EntityType;
import com.jadi.mini_jira.enums.RoleName;
import com.jadi.mini_jira.repository.ActivityRepository;
import com.jadi.mini_jira.repository.RoleRepository;
import com.jadi.mini_jira.repository.UserRepository;
import com.jadi.mini_jira.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
public class AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;

    private final ActivityRepository activityRepository;

    public AuthService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtil jwtUtil, ActivityRepository activityRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.activityRepository = activityRepository;
    }

    public void register(RegisterRequest request) {

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        if(userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email Id already exits");
        }

        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Default role is not found"));

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.getRoles().add(userRole);

        userRepository.save(user);

        activityRepository.save(
                new ActivityLog(

                        ActivityType.USER_REGISTERED,
                        EntityType.USER,
                        username,
                        "User Created",
                        LocalDateTime.now()

                )
        );


    }

    public String login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(),request.getPassword())
        );

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        activityRepository.save(
                new ActivityLog(
                        ActivityType.USER_LOGIN,
                        EntityType.USER,
                        username,
                        "User Login",
                        LocalDateTime.now()

                )
        );

        return jwtUtil.generateToken(request.getUsername());
    }
}
