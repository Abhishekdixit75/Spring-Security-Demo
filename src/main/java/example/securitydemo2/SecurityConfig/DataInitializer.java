package example.securitydemo2.SecurityConfig;

import example.securitydemo2.Enums.Roles;
import example.securitydemo2.Model.Users;
import example.securitydemo2.Repositories.UserDetailsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserDetailsRepository userDetailsRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserDetailsRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        this.userDetailsRepository = userDetailsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // create admin user
        final String adminUsername = "admin";
        final String adminRawPassword = "admin1234";
        final Roles adminRole = Roles.ADMIN;

        Optional<Users> existingAdmin = userDetailsRepository.findByUsername(adminUsername);
        if (existingAdmin.isPresent()) {
            Users u = existingAdmin.get();
            // update password and role every run to ensure admin credentials
            u.setPassword(passwordEncoder.encode(adminRawPassword));
            u.setRole(adminRole);
            userDetailsRepository.save(u);
            System.out.println("Updated admin user password/role");
        } else {
            Users u = new Users();
            u.setUsername(adminUsername);
            u.setPassword(passwordEncoder.encode(adminRawPassword));
            u.setRole(adminRole);
            userDetailsRepository.save(u);
            System.out.println("Created admin user");
        }

        // create regular user
        final String userUsername = "user";
        final String userRawPassword = "user1234";
        final Roles userRole = Roles.USER;

        Optional<Users> existingUser = userDetailsRepository.findByUsername(userUsername);
        if (existingUser.isPresent()) {
            Users u = existingUser.get();
            // update password and role every run to ensure user credentials
            u.setPassword(passwordEncoder.encode(userRawPassword));
            u.setRole(userRole);
            userDetailsRepository.save(u);
            System.out.println("Updated regular user password/role");
        } else {
            Users u = new Users();
            u.setUsername(userUsername);
            u.setPassword(passwordEncoder.encode(userRawPassword));
            u.setRole(userRole);
            userDetailsRepository.save(u);
            System.out.println("Created regular user");
        }
    }
}
