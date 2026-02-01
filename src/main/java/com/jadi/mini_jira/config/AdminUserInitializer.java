//package com.jadi.mini_jira.config;
//
//import com.jadi.mini_jira.entity.Role;
//import com.jadi.mini_jira.entity.User;
//import com.jadi.mini_jira.enums.RoleName;
//import com.jadi.mini_jira.repository.RoleRepository;
//import com.jadi.mini_jira.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.core.Ordered;
//import org.springframework.core.annotation.Order;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//import java.util.Set;
//
//@Component
//@Order(Ordered.LOWEST_PRECEDENCE)
//public class AdminUserInitializer implements ApplicationRunner {
//
//    private final UserRepository userRepository;
//    private final RoleRepository roleRepository;
//    private final PasswordEncoder passwordEncoder;
//
//
//    @Value("${app.admin.username}")
//    private String adminUsername;
//
//    @Value("${app.admin.email}")
//    private String adminEmail;
//
//    @Value("${app.admin.password}")
//    private String adminPassword;
//
//    public AdminUserInitializer(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
//        this.userRepository = userRepository;
//        this.roleRepository = roleRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//
//        if (userRepository.existsByUsername(adminUsername)) {
//            return;
//        }
//
//        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
//                .orElseThrow(() -> new IllegalStateException("ROLE_ADMIN missing"));
//
//        User admin = new User();
//        admin.setUsername(adminUsername);
//        admin.setEmail(adminEmail);
//        admin.setPassword(passwordEncoder.encode(adminPassword));
//        admin.setRoles(Set.of(adminRole));
//
//        userRepository.save(admin);
//
//
//
//    }
//}
