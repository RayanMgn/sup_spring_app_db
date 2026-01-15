package com.example.Spring_App.security;

import com.example.Spring_App.service.UsersService;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.Arrays;


import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilter securityFilter(){
            return new SecurityFilter();
        }

        @Bean
        public UsersService usersService(){
            return new UsersService();
        }

        @Bean
        public BCryptPasswordEncoder passwordEncoder(){
            return new BCryptPasswordEncoder();
        }

        @Bean
        public DaoAuthenticationProvider authenticationProvider(){
            DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(usersService());// récupérer le user associer a l'email
            daoAuthenticationProvider.setPasswordEncoder(passwordEncoder()); // vérifier le mdp
            return daoAuthenticationProvider;
        }

        @Bean
        public SecurityFilterChain apiSecurity(HttpSecurity http) throws Exception {

            return http
                    .csrf(csrf -> csrf.disable())
                    .exceptionHandling(excHand -> excHand.accessDeniedPage("/error/403"))
                    .authorizeHttpRequests((auth) -> auth
                            .requestMatchers("/","/images/**").permitAll()
                            .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")
                            .requestMatchers("/api/auth/**", "/users/**").permitAll()
                            .requestMatchers("/api/user/**").authenticated()
                            .requestMatchers("/api/auth/register", "/api/auth/login").permitAll()
                            //.requestMatchers("/api/**","/error/**","/images/**").permitAll()
                            //.requestMatchers("/file/upload").hasAnyAuthority("ADMIN")
                            .anyRequest().authenticated()
                    )
                    //.exceptionHandling(ex -> ex.accessDeniedHandler(accessDeniedHandler()))
                    .cors(Customizer.withDefaults())
                    .addFilterBefore(securityFilter(), UsernamePasswordAuthenticationFilter.class)
                    .build();
        }



        @Bean
        public CorsConfigurationSource corsConfigurationSource() {
            final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
            CorsConfiguration config = new CorsConfiguration();
            config.addAllowedHeader("X-XSRF-TOKEN");
            config.setAllowedHeaders(Arrays.asList("Origin", "Content-Type", "Accept", "Authorization"));
            config.setAllowedMethods(Arrays.asList("GET", "HEAD", "POST", "PUT", "DELETE", "OPTIONS"));
            config.setAllowedOrigins(Arrays.asList("http://localhost:4200","https://rdvdog.akov-developpement.fr", "https://rdv.local", "https://vetolob.fr"));
            config.setAllowCredentials(true); // This is important since we are using session cookies
            source.registerCorsConfiguration("/**", config);
            return source;
        }
}




