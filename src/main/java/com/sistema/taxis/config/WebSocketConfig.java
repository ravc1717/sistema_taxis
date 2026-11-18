package com.sistema.taxis.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    // Endpoint donde los clientes (panel.html) se conectan
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/gps") // 👈 URL de conexión WebSocket
                .setAllowedOriginPatterns("*") // permite cualquier origen
                .withSockJS(); // soporte para navegadores sin WebSocket nativo
    }

    // Configuración del broker de mensajes
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Prefijo para los canales de salida (suscripciones)
        registry.enableSimpleBroker("/topic");

        // Prefijo para los mensajes que envían los clientes
        registry.setApplicationDestinationPrefixes("/app");
    }
}
