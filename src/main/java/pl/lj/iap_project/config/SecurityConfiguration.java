package pl.lj.iap_project.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.OncePerRequestFilter;
import pl.lj.iap_project.service.impl.AppUserDetailsServiceImpl;

import java.io.IOException;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    private UserDetailsService userDetailsService; // ← Spring sam wykryje AppUserDetailsServiceImpl

    @Autowired
    private CustomAuthenticationSuccessHandler successHandler;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(BCryptPasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService); // ← z pola, nie z parametru
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public Filter loggingFilter() {
        return new OncePerRequestFilter() {
            @Override
            protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                    throws ServletException, IOException {
                System.out.println("Request URI: " + request.getRequestURI());
                filterChain.doFilter(request, response);
            }
        };
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring().requestMatchers("/WEB-INF/**");
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        /*
        http.csrf().disable()
                .authorizeHttpRequests(authz -> authz
                        .anyRequest().permitAll()
                );
        */

        http.authenticationProvider(authenticationProvider(passwordEncoder())) // ← TO DODAĆ
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/register", "/login", "/hello", "/api/registration/**",
                                "/css/**", "/js/**", "/images/**", "/webjars/**", "/favicon.ico", "/",
                                "/register-success", "/registration-success", "/api/vehicles").permitAll()

                        .requestMatchers("/dashboard", "/offer", "/my-reservations").hasAnyAuthority("ROLE_CLIENT", "ROLE_ADMIN")
                        .requestMatchers("/dashboard-manager", "/all-reservations", "/reservation/accept/**",
                                "/reservation/reject/**", "/client-list", "/delete-user/**").hasAnyAuthority("ROLE_MANAGER", "ROLE_ADMIN")
                        .requestMatchers("/delete-user/**", "/edit-user/**").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers("/dashboard-admin").hasAuthority("ROLE_ADMIN")

                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .successHandler(successHandler) // ← zamiast .defaultSuccessUrl(...)
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/hello?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/access-denied")
                )
                .sessionManagement(session -> session
                        .maximumSessions(1)
                        .expiredUrl("/login?expired=true")
                );



        return http.build();
    }
}