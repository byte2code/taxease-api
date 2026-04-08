package com.CodingNinjas.TaxEase.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

@Configuration
public class TaxSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
			/*
			 * // Only ADMIN can access these .antMatchers("/api/tax/approve/**",
			 * "/api/tax/reject/**").hasRole("ADMIN")
			 * 
			 * // Only NORMAL users can access this
			 * .antMatchers("/api/tax/all").hasRole("NORMAL")
			 * 
			 * // All other /api/tax/** can be accessed by both
			 * .antMatchers("/api/tax/**").hasAnyRole("NORMAL", "ADMIN")
			 */
			// Any other request
			.anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults()); // Use Basic Auth

        return http.build();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsService(PasswordEncoder encoder) {
        UserDetails normalUser = User.withUsername("john")
                .password(encoder.encode("john123"))
                .roles("NORMAL")
                .build();

        UserDetails adminUser = User.withUsername("steve")
                .password(encoder.encode("abc123"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(normalUser, adminUser);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
