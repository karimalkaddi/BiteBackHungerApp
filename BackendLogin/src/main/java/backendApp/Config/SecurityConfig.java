package backendApp.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import backendApp.Filter.CsrfCookieFilter;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

/**
 * This is the main security configuration class that sets up Spring Security
 * It configures how the application handles security, authentication, and authorization
 */
@Configuration  // Tells Spring this is a configuration class
@EnableWebSecurity  // Enables Spring Security's web security support
public class SecurityConfig {

    /**
     * This method configures the security filter chain
     * It determines which URLs are protected and how they are protected
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF for testing (in production, you should enable it)
            .csrf(csrf -> csrf.disable())
            
            // Configure which URLs are accessible
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/**").permitAll()  // Allow all requests for testing
            )
            
            // Allow H2 console to be accessed (needed for development)
            .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()));

        return http.build();
    }

    /**
     * This bean creates the password encoder that will be used throughout the application
     * BCryptPasswordEncoder is a secure way to hash passwords
     * It automatically handles salt generation and storage
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
