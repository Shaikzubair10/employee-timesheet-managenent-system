package com.zubair.employeetimesheet.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(
                customUserDetailsService);

        provider.setPasswordEncoder(
                passwordEncoder);

        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // PUBLIC ENDPOINTS
                        .requestMatchers(
                                "/auth/**",
                                "/forgot-password/**",
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/test-email")
                        .permitAll()

                        // ADMIN DASHBOARD
                        .requestMatchers(
                                "/dashboard/admin")
                        .hasRole("ADMIN")

                        // MANAGER DASHBOARD
                        .requestMatchers(
                                "/dashboard/manager")
                        .hasRole("MANAGER")

                        // TEAM LEADER DASHBOARD
                        .requestMatchers(
                                "/dashboard/teamleader")
                        .hasRole("TEAM_LEADER")

                        // EMPLOYEE DASHBOARD
                        .requestMatchers(
                                "/dashboard/employee")
                        .hasRole("EMPLOYEE")

                        // MANAGER MODULE
                        .requestMatchers(
                                "/manager/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER")

                        // ADMIN ONLY
                        .requestMatchers(
                                "/requests",
                                "/requests/**")
                        .hasRole("ADMIN")

                        // EMPLOYEE MANAGEMENT
                        .requestMatchers(
                                "/employees",
                                "/employees/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "TEAM_LEADER")

                        // TASK MANAGEMENT
                        .requestMatchers(
                                "/tasks",
                                "/tasks/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "TEAM_LEADER",
                                "EMPLOYEE")

                        // TIMESHEETS
                        .requestMatchers(
                                "/timesheets",
                                "/timesheets/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "TEAM_LEADER",
                                "EMPLOYEE")

                        // PROFILE & NOTIFICATIONS
                        .requestMatchers(
                                "/profile",
                                "/notifications",
                                "/notifications/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "TEAM_LEADER",
                                "EMPLOYEE")

                        // LEAVE APPROVAL
                        .requestMatchers(
                                "/leaves/pending",
                                "/leaves/approve/**",
                                "/leaves/reject/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "TEAM_LEADER")

                        // LEAVES
                        .requestMatchers(
                                "/leaves",
                                "/leaves/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "TEAM_LEADER",
                                "EMPLOYEE")

                        .anyRequest()
                        .authenticated())

                .authenticationProvider(
                        authenticationProvider())

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class)

                .httpBasic(httpBasic ->
                        httpBasic.disable());

        return http.build();
    }
}