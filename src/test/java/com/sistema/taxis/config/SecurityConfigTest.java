package com.sistema.taxis.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SecurityConfigTest {

    @Test
    void debeCargarUserDetailsService() {

        SecurityConfig config = new SecurityConfig();

        UserDetailsService userDetailsService =
                config.userDetailsService();

        assertNotNull(userDetailsService);
    }

    @Test
    void debeEncontrarUsuarioAdmin() {

        SecurityConfig config = new SecurityConfig();

        UserDetailsService userDetailsService =
                config.userDetailsService();

        UserDetails usuario =
                userDetailsService.loadUserByUsername("admin");

        assertNotNull(usuario);
        assertEquals("admin", usuario.getUsername());
        assertEquals("{noop}1234", usuario.getPassword());
    }

    @Test
    void usuarioAdminDebeTenerRolAdmin() {

        SecurityConfig config = new SecurityConfig();

        UserDetailsService userDetailsService =
                config.userDetailsService();

        UserDetails usuario =
                userDetailsService.loadUserByUsername("admin");

        assertNotNull(usuario);
        assertEquals(
                "ROLE_ADMIN",
                usuario.getAuthorities()
                        .iterator()
                        .next()
                        .getAuthority()
        );
    }
}
