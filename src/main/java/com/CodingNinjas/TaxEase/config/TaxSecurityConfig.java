package com.codingNinjas.taxEase.config;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.authority.mapping.GrantedAuthoritiesMapper;
import org.springframework.security.oauth2.core.user.OAuth2UserAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class TaxSecurityConfig {

    @Value("${spring.security.oauth2.client.provider.keycloak.issuer-uri}")
    private String issuerUri;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

//	http.authorizeHttpRequests(
//		auth -> auth.requestMatchers("/user/signup", "/login", "/css/**", "/js/**", "/images/**").permitAll()
//			.anyRequest().authenticated())
//		.formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/user/all", true).permitAll())
//		.oauth2Login(oauth2 -> oauth2.loginPage("/login").defaultSuccessUrl("/user/all", true)
//			.userInfoEndpoint(userInfo -> userInfo.userAuthoritiesMapper(userAuthoritiesMapper())))
//		.oauth2ResourceServer(rs -> rs.jwt());
	
	http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(authorize -> authorize
            .requestMatchers(
                "/user/signup",
                "/login",
                "/css/**",
                "/js/**",
                "/images/**"
            ).permitAll()
            .anyRequest().authenticated()
        )
        .oauth2Login(oauth2 -> oauth2
            .loginPage("/login")
            .defaultSuccessUrl("/user/all")
        );

	return http.build();
    }

    @Bean
    public GrantedAuthoritiesMapper userAuthoritiesMapper() {
	return (authorities) -> {
	    Set<GrantedAuthority> mapped = new HashSet<>();

	    for (GrantedAuthority g : authorities) {

		if (g instanceof SimpleGrantedAuthority) {
		    String name = g.getAuthority();
		    mapped.add(new SimpleGrantedAuthority(name.startsWith("ROLE_") ? name : "ROLE_" + name));

		} else if (g instanceof OAuth2UserAuthority) {
		    OAuth2UserAuthority oAuth2UserAuthority = (OAuth2UserAuthority) g;
		    Map<String, Object> attrs = oAuth2UserAuthority.getAttributes();

		    // realm_access.roles
		    Object realmAccess = attrs.get("realm_access");
		    if (realmAccess instanceof Map) {
			Object roles = ((Map<?, ?>) realmAccess).get("roles");
			if (roles instanceof Collection) {
			    for (Object r : (Collection<?>) roles) {
				mapped.add(new SimpleGrantedAuthority("ROLE_" + r.toString()));
			    }
			}
		    }

		    // resource_access.<client>.roles
		    Object resourceAccess = attrs.get("resource_access");
		    if (resourceAccess instanceof Map) {
			Map<?, ?> ra = (Map<?, ?>) resourceAccess;
			for (Object clientEntry : ra.values()) {
			    if (clientEntry instanceof Map) {
				Object roles = ((Map<?, ?>) clientEntry).get("roles");
				if (roles instanceof Collection) {
				    for (Object r : (Collection<?>) roles) {
					mapped.add(new SimpleGrantedAuthority("ROLE_" + r.toString()));
				    }
				}
			    }
			}
		    }

		    // generic roles
		    Object rolesClaim = attrs.get("roles");
		    if (rolesClaim instanceof Collection) {
			for (Object r : (Collection<?>) rolesClaim) {
			    mapped.add(new SimpleGrantedAuthority("ROLE_" + r.toString()));
			}
		    }
		}
	    }

	    return mapped.stream().collect(Collectors.toList());
	};
    }

    @Bean
    public JwtDecoder jwtDecoder() {
	return JwtDecoders.fromIssuerLocation(issuerUri);
    }
}
