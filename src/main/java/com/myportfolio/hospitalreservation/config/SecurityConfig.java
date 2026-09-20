package com.myportfolio.hospitalreservation.config;

import com.myportfolio.hospitalreservation.security.JwtFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.ExceptionTranslationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

//        http.formLogin((formLogin) -> formLogin.loginPage("/login")
//                .defaultSuccessUrl("/")
//                .failureUrl("/fail")
//        );
        http.sessionManagement((session) -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );
        http.csrf((csrf) -> csrf.disable());
        http.authorizeHttpRequests((authorize) -> authorize
                .requestMatchers("/error/**").permitAll()

                .requestMatchers("/api/admin/**", "/admin/**")
                .hasRole("ADMIN")

                .requestMatchers(
                        "/api/reservations/**",
                        "/api/vaccine-reservations/**",
                        "/api/vaccine-schedules/*/reservations",
                        "/myPage",
                        "/reservation/success/*",
                        "/vaccines/schedules/*/reserve",
                        "/vaccines/reservation/success/*",
                        "/myPage/reservations/*/cancel",
                        "/myPage/vaccine-reservations/*/cancel",
                        "/myPage/reservations/*/change"
                ).hasRole("USER")

                .requestMatchers(
                        "/",
                        "/login",
                        "/registerPage",
                        "/register",
                        "/api/auth/tokens",
                        "/api/members",
                        "/api/departments",
                        "/api/departments/*/doctors",
                        "/api/doctors",
                        "/api/doctors/*",
                        "/api/doctors/*/reservation-slots",
                        "/api/vaccines",
                        "/doctors/detail/*",
                        "/doctors/search",
                        "/vaccines",
                        "/images/**",
                        "/css/**",
                        "/js/**",
                        "/variable/**",
                        "/basic/**",
                        "/opt/**",
                        "/pessi/**",
                        "/boards/**",
                        "/likes/**",
                        "/stocks/**",
                        "/cafe/**",
                        "/dau/**"
                ).permitAll()

                .anyRequest().authenticated()
        ).exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) -> {
                    String uri = request.getRequestURI();

                    if (uri.startsWith("/api/")) {
                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                        response.setContentType("application/json; charset=UTF-8");
                        response.getWriter().write("""
                    {
                      "status": "fail",
                      "message": "로그인이 필요합니다."
                    }
                    """);
                        return;
                    }

                    response.sendRedirect("/login");
                })

                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    String uri = request.getRequestURI();

                    if (uri.startsWith("/api/")) {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        response.setContentType("application/json; charset=UTF-8");
                        response.getWriter().write("""
                    {
                      "status": "fail",
                      "message": "접근 권한이 없습니다."
                    }
                    """);
                        return;
                    }

                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.setContentType("text/html; charset=UTF-8");
                    response.getWriter().write("""
                        <script>
                            alert('접근 권한이 없습니다.');
                            location.href = '/';
                        </script>
                    """);

                })
        );
        http.addFilterBefore(new JwtFilter(), ExceptionTranslationFilter.class);
        return http.build();
    }
}
