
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

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Enable CSRF with custom CSRF token repository and handler
            .csrf(csrf -> csrf.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                .csrfTokenRequestHandler(new SpaCsrfTokenRequestHandler()))
            
            // Allow access to the H2 console and /csrf-token
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/h2-console/**").permitAll()  // Allow all requests to H2 console
                .requestMatchers("/csrf-token").permitAll()  // Allow access to /csrf-token
                .requestMatchers(HttpMethod.POST, "/NormalUsers/AddUser").permitAll()  // Allow POST request to AddUser
                .anyRequest().authenticated()  // Secure all other requests
            )

            // Disable CSRF specifically for H2 console and csrf-token URL
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**", "/csrf-token")  // Disable CSRF for H2 console and csrf-token
            )

            // Allow H2 console to be rendered in a frame
            .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable())) 

            // Add custom filter after BasicAuthenticationFilter
            .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
