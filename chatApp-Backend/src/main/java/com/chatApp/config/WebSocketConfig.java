package com.chatApp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {


    @Override

    public void configureMessageBroker(MessageBrokerRegistry config) {
        //it enables simple in memory broker
        config.enableSimpleBroker("/topic");

        //it used to handle  serverside controller
        config.setApplicationDestinationPrefixes("/app");

        // /app/chat
        // server- side: @MessagingMapping("/chat")
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat") // connection Establishment
                .setAllowedOrigins("http://localhost:3000")
                .withSockJS();
    }
    // connection established on /chat endpoint
}