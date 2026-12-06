package com.harshitha.springsecurity.springsecurity.config;

import com.harshitha.springsecurity.springsecurity.entities.enums.Permission;
import com.harshitha.springsecurity.springsecurity.filters.JwtAuthFilter;
import com.harshitha.springsecurity.springsecurity.handlers.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.harshitha.springsecurity.springsecurity.entities.enums.Role.ADMIN;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oauth2SuccessHandler;

    private final String[] publicHandlers= {
        "/auth/**","/home.html","/posts", "/posts/**"
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(publicHandlers).permitAll()
                        .requestMatchers("/posts/**").hasRole(ADMIN.name())
                        .requestMatchers(HttpMethod.POST, "/posts/**").hasAnyAuthority(Permission.POST_CREATE.name())
                        .requestMatchers(HttpMethod.GET, "/posts/**").hasAnyAuthority(Permission.POST_VIEW.name())
                        .requestMatchers(HttpMethod.PUT, "/posts/**").hasAnyAuthority(Permission.POST_UPDATE.name())
                        .requestMatchers(HttpMethod.DELETE, "/posts/**").hasAnyAuthority(Permission.POST_DELETE.name())
                       // .requestMatchers("/posts/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .oauth2Login(oauth2client ->
                        oauth2client
                                .failureUrl("/login?error=true")
                                .successHandler(oauth2SuccessHandler))
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable());

        return http.build();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
        return config.getAuthenticationManager();
    }


    /*@Bean
    UserDetailsService userDetailsService() {
        UserDetails normalUser = User.withUsername("harshu")
                .password(passwordEncoder().encode("harshu123"))
                .roles("USER")
                .build();

        UserDetails adminUser = User.withUsername("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(normalUser, adminUser);
    }*/

}
