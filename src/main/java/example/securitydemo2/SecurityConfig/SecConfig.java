package example.securitydemo2.SecurityConfig;

import example.securitydemo2.Enums.Permissions;
import example.securitydemo2.Enums.Roles;
import example.securitydemo2.JWT.Filter.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecConfig {

    @Autowired
    JwtAuthFilter jwtAuthFilter;

    @Bean
    // here we are telling the spring to use the basic authentication, and not the form based authentication
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS).permitAll()
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/authenticate/**").permitAll()
//                        .requestMatchers("/health/**").hasRole(Roles.ADMIN.name())
//                        .requestMatchers(HttpMethod.DELETE, "/delete/**").hasAuthority(Permissions.APP_DELETE.name())  // instead of using them, we can use the @PreAuthotize() or @PostAuthorize annotations
//                        .requestMatchers(HttpMethod.POST, "/write/**").hasAuthority(Permissions.APP_WRITE.name()) // because this config may work when we have less APIs in our application, but at a big scale this config will grow too much
                        .anyRequest().authenticated())
                .csrf(AbstractHttpConfigurer::disable)
                .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.sameOrigin()));

//              .httpBasic(withDefaults()); // this will configure the 'basicAuthenticationFilter', we remove this for the implementation of the 'UsernamePasswordAuthenticationFilter'

        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(PasswordEncoder passwordEncoder, UserDetailsService customUserDetailsService) {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(customUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(daoAuthenticationProvider);
    }
}
