package com.example.project3.Config;

import com.example.project3.Service.MyUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class ConfigSecurity {

    private final MyUserDetailsService myUserDetailsService;

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(myUserDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .and()
                .authenticationProvider(daoAuthenticationProvider())
                .authorizeHttpRequests()

                // 🔹 Auth
                .requestMatchers("/api/v1/auth/register").permitAll()
                .requestMatchers("/api/v1/auth/login").permitAll()

                // 🔹 Customer
                .requestMatchers("/api/v1/customers/register").permitAll()
                .requestMatchers("/api/v1/customers/get/**").hasAnyAuthority("ADMIN", "CUSTOMER")
                .requestMatchers("/api/v1/customers/update/**").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/customers/delete/**").hasAuthority("ADMIN")

                // 🔹 Employee
                .requestMatchers("/api/v1/employees/register").hasAuthority("ADMIN")
                .requestMatchers("/api/v1/employees/get/**").hasAnyAuthority("ADMIN", "EMPLOYEE")
                .requestMatchers("/api/v1/employees/update/**").hasAuthority("EMPLOYEE")
                .requestMatchers("/api/v1/employees/delete/**").hasAuthority("ADMIN")

                // 🔹 Account
                .requestMatchers("/api/v1/accounts/create").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/accounts/activate/**").hasAuthority("EMPLOYEE")
                .requestMatchers("/api/v1/accounts/details/**").hasAnyAuthority("EMPLOYEE", "ADMIN")
                .requestMatchers("/api/v1/accounts/deposit/**").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/accounts/withdraw/**").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/accounts/transfer/**").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/accounts/myAccounts/**").hasAuthority("CUSTOMER")
                .requestMatchers("/api/v1/accounts/block/**").hasAuthority("ADMIN")

                // 🔹 Default
                .anyRequest().authenticated()
                .and()
                .logout().logoutUrl("/api/v1/auth/logout")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .and()
                .httpBasic();

        return http.build();
    }
}
