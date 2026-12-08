package com.tienda;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**", "/js/**", "/webjars/**", "/login", "/img/**", "/registro/**").permitAll()
                .requestMatchers("/usuario/**", "/rol/**", "/constante/**", "/producto/admin/**", "/categoria/guardar", "/categoria/eliminar").hasRole("ADMIN")
                .requestMatchers("/categoria/**", "/consultas/**").hasAnyRole("ADMIN", "VENDEDOR")
                .requestMatchers("/acceso_denegado").authenticated()
                .anyRequest().authenticated())
            .formLogin(login -> login.loginPage("/login")
                .defaultSuccessUrl("/", true).permitAll())
            .logout(logout -> logout.logoutSuccessUrl("/login?logout").permitAll())
            .exceptionHandling(ex -> ex.accessDeniedPage("/acceso_denegado"))
            .build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean public UserDetailsService usuarios(com.tienda.repositorio.UsuarioRepository repo) {
        return nombre -> repo.findByUsername(nombre).map(u -> User.withUsername(u.getUsername()).password(u.getPassword()).disabled(!u.getActivo()).roles(u.getRoles().stream().map(com.tienda.modelo.Rol::getRol).toArray(String[]::new)).build()).orElseThrow(() -> new org.springframework.security.core.userdetails.UsernameNotFoundException(nombre));
    }
}