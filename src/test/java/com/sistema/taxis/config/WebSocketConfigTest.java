
package com.sistema.taxis.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.StompWebSocketEndpointRegistration;

class WebSocketConfigTest {

    private WebSocketConfig config;

    @BeforeEach
    void setUp() {
        config = new WebSocketConfig();
    }

    @Test
    void debeCrearInstancia() {
        assertNotNull(config);
    }

    @Test
    void debeImplementarLaInterfazCorrecta() {
        assertNotNull(config);
        assertEquals(
                true,
                config instanceof org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer
        );
    }

    @Test
    void debeConfigurarElBrokerDeMensajes() {

        MessageBrokerRegistry registry =
                mock(MessageBrokerRegistry.class);

        config.configureMessageBroker(registry);

        verify(registry).enableSimpleBroker("/topic");
        verify(registry).setApplicationDestinationPrefixes("/app");
    }

    @Test
    void debeRegistrarEndpointGpsConSockJs() {

        StompEndpointRegistry registry =
                mock(StompEndpointRegistry.class);

        StompWebSocketEndpointRegistration endpoint =
                mock(StompWebSocketEndpointRegistration.class);

        when(registry.addEndpoint("/gps"))
                .thenReturn(endpoint);

        when(endpoint.setAllowedOriginPatterns("*"))
                .thenReturn(endpoint);

        config.registerStompEndpoints(registry);

        verify(registry).addEndpoint("/gps");
        verify(endpoint).setAllowedOriginPatterns("*");
        verify(endpoint).withSockJS();
    }

    @Test
    void debeTenerAnotacionConfiguration() {

        assertNotNull(
                WebSocketConfig.class.getAnnotation(
                        org.springframework.context.annotation.Configuration.class
                )
        );
    }

    @Test
    void debeTenerAnotacionEnableWebSocketMessageBroker() {

        assertNotNull(
                WebSocketConfig.class.getAnnotation(
                        org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker.class
                )
        );
    }
}
