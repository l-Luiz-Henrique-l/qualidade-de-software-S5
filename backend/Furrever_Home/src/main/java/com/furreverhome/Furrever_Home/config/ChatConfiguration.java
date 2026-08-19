package com.furreverhome.Furrever_Home.config;

import com.furreverhome.Furrever_Home.services.chat.ChatProviderService;
import com.furreverhome.Furrever_Home.services.chat.StreamChatProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for configuring chat-related beans.
 */
@Configuration
public class ChatConfiguration {

    /**
     * Bean definition for creating a chat provider service.
     * @return ChatProviderService instance, specifically a StreamChatProvider.
     */
    @Bean
    public ChatProviderService chatProviderService() {
        return new StreamChatProvider();
    }
}