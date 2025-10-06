package com.greens.security;
import com.greens.model.User;
import com.greens.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Optional;
public class JwtAuthenticationFilter  extends OncePerRequestFilter {
	

	  private final JwtUtil jwtUtil;
	    private final UserRepository userRepository;

	    public JwtAuthenticationFilter(JwtUtil jwtUtil, UserRepository userRepository) {
	        this.jwtUtil = jwtUtil;
	        this.userRepository = userRepository;
	    }

	    @Override
	    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
	            throws ServletException, IOException {
	        String header = req.getHeader("Authorization");
	        if (header != null && header.startsWith("Bearer ")) {
	            String token = header.substring(7);
	            if (jwtUtil.validateToken(token)) {
	                String username = jwtUtil.getUsernameFromToken(token);
	                Optional<User> userOpt = userRepository.findByUsername(username);
	                if (userOpt.isPresent()) {
	                    User user = userOpt.get();
	                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
	                            user, null, Collections.emptyList());
	                    SecurityContextHolder.getContext().setAuthentication(auth);
	                }
	            }
	        }
	        chain.doFilter(req, res);
	    }
}
