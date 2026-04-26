package com.codingNinjas.taxEase.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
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
import org.springframework.security.oauth2.core.oidc.user.OidcUserAuthority;
import org.springframework.security.oauth2.core.user.OAuth2UserAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

import com.codingNinjas.taxEase.model.Role;
import com.codingNinjas.taxEase.model.User;
import com.codingNinjas.taxEase.repository.UserRepository;
import com.nimbusds.jose.shaded.gson.internal.LinkedTreeMap;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class TaxSecurityConfig {

    @Value("${spring.security.oauth2.client.provider.keycloak.issuer-uri}")
    private String issuerUri;
    
    private final UserRepository userRepository;

    public TaxSecurityConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(
			auth -> auth.requestMatchers("/user/signup", "/login", "/css/**", "/js/**", "/images/**")
				.permitAll().anyRequest().authenticated())
		.oauth2Login(oauth2 -> oauth2.loginPage("/login").defaultSuccessUrl("/user/all")).oauth2ResourceServer(
			oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));

	return http.build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
	JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
	converter.setJwtGrantedAuthoritiesConverter(jwt -> {
	    Collection<GrantedAuthority> authorities = new ArrayList<>();

	    // Extract roles from realm_access
	    Map<String, Object> claimsMap = jwt.getClaims();
	    Object realmAccess = claimsMap.get("realm_access");
	    if (realmAccess != null) {
		LinkedTreeMap<String, List<String>> roleMap = (LinkedTreeMap<String, List<String>>) realmAccess;
		List<String> roles = new ArrayList<>(roleMap.get("roles"));
		authorities.addAll(roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList()));
	    }
	    return authorities;
	});
	return converter;
    }

    @Bean
    public GrantedAuthoritiesMapper userAuthoritiesMapper() {

        return authorities -> {

            Set<GrantedAuthority> mappedAuthorities = new HashSet<>();

            authorities.forEach(authority -> {

                // Keycloak login
                if (authority instanceof OAuth2UserAuthority) {

                    OAuth2UserAuthority oauth2Auth = (OAuth2UserAuthority) authority;
                    Map<String, Object> attributes = oauth2Auth.getAttributes();

                    if (attributes.containsKey("realm_access")) {
                        Map<String, Object> realmAccess =
                                (Map<String, Object>) attributes.get("realm_access");

                        if (realmAccess.containsKey("roles")) {
                            List<String> roles =
                                    (List<String>) realmAccess.get("roles");

                            roles.forEach(role ->
                                    mappedAuthorities.add(
                                            new SimpleGrantedAuthority("ROLE_" + role.toUpperCase())
                                    )
                            );
                        }
                    }
                }

                // Google login
                if (authority instanceof OidcUserAuthority) {

                    OidcUserAuthority oidcAuth = (OidcUserAuthority) authority;
                    String email = oidcAuth.getIdToken().getEmail();

                    User user = userRepository.findByEmail(email)
                            .orElseThrow(() ->
                                    new RuntimeException("User not found with email: " + email)
                            );

                    Set<Role> roles = user.getRoles();

                    roles.forEach(role ->
                            mappedAuthorities.add(
                                    new SimpleGrantedAuthority(role.getRoleName())
                            )
                    );
                }
            });

            return mappedAuthorities;
        };
    }


    @Bean
    public JwtDecoder jwtDecoder() {
	return JwtDecoders.fromIssuerLocation("https://lemur-0.cloud-iam.com/auth/realms/tax-ease");
    }
}
