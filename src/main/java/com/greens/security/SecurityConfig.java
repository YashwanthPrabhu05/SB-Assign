package com.greens.security;
import com.greens.repository.UserRepository;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	 private final JwtUtil jwtUtil;
	    private final UserRepository userRepository;

	    public SecurityConfig(JwtUtil jwtUtil, UserRepository userRepository) {
	        this.jwtUtil = jwtUtil;
	        this.userRepository = userRepository;
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    public JwtAuthenticationFilter jwtAuthenticationFilter() {
	        return new JwtAuthenticationFilter(jwtUtil, userRepository);
	    }

	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http.csrf().disable()
	            .authorizeHttpRequests()
	            .requestMatchers("/api/auth/**").permitAll()
	            .anyRequest().authenticated()
	            .and()
	            .addFilterBefore(jwtAuthenticationFilter(), org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);
	        return http.build();
	    }

	    @Bean
	    public AuthenticationManager authManager(AuthenticationConfiguration cfg) throws Exception {
	        return cfg.getAuthenticationManager();
	    }
}
