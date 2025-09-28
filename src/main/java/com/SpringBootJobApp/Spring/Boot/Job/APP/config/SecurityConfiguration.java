package com.SpringBootJobApp.Spring.Boot.Job.APP.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        // 1.  Disabling csrf
////        http.csrf(customizer-> customizer.disable());  --> deprecated
//        http.csrf(AbstractHttpConfigurer::disable);
//        // 2. Enabling the username and password
//        http.authorizeHttpRequests(authorizeRequests -> authorizeRequests.anyRequest().authenticated());
//        // Providing the form login
////        http.formLogin(Customizer.withDefaults());
//        // Using httpBasics for security
//        http.httpBasic(Customizer.withDefaults());
//        // By default, the session management is stateful, Making it stateless
////        http.sessionManagement(Customizer.withDefaults());
//        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//        // for the stateless session management we don't need form login also in stateless we don't have to use CSRF token
//
//        return http.build();
//    }

        @Autowired
        private UserDetailsService userDetailsService;

        @Bean
        public AuthenticationProvider authenticationProvider() {
            DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
            daoAuthenticationProvider.setUserDetailsService(userDetailsService);
            daoAuthenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder(12));
           //  Using NoOpPasswordEncoder as we are storing plain text  in db temporarily (for quick testing).
//            daoAuthenticationProvider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
            return daoAuthenticationProvider;
        }


        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http
                    // 1. Disable CSRF (since we’re going stateless)
                    .csrf(AbstractHttpConfigurer::disable)
                    // 2. Require authentication for all requests
                    .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                    // 3. Use HTTP Basic authentication
                    .httpBasic(Customizer.withDefaults())
                    // 4. Make session management stateless
                    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .build();
        }


//    @Bean
//    public UserDetailsService userDetailsService() {
//            UserDetails user = User.withDefaultPasswordEncoder().username("sai").password("Sai@1").roles("USER").build();
//            return new InMemoryUserDetailsManager(user);
//     }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Static data
//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
//        UserDetails user = User.builder()
//                .username("sai")
//                .password(passwordEncoder.encode("Sai@1"))
//                .roles("USER")
//                .build();
//
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password(passwordEncoder.encode("Admin@1"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(user, admin);
//    }

}
