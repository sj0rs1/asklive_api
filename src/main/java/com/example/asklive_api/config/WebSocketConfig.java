package com.example.asklive_api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.util.List;

@Configuration
@EnableWebSocketMessageBroker // turns on STOMP (Simple Text Oriented Messaging Protocol) support (broker, message channels, SimpMessagingTemplate)
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    private final List<String> allowedOriginPatterns;

    public WebSocketConfig(
            @Value("${app.cors.allowed-origin-patterns}") List<String> allowedOriginPatterns) { 
        this.allowedOriginPatterns = allowedOriginPatterns; // reads application.properties "cors.allowed-origin-patterns"
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws") // ws://api/ws is where browsers open the connection
                .setAllowedOriginPatterns(allowedOriginPatterns.toArray(String[]::new)); // handshake is rejected if the page's origin isn't in "allowedOriginPatterns"
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic"); // opens in memory broker: routes /topic/... messages to subscribers
        // /topic/session/ABC123/poll <- example
        // no "/app" prefix set, so clients can't send messages; they only subscribe, writes go through REST
    }

}