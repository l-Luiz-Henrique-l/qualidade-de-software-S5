package com.furreverhome.furreverhome.services.chat;

import com.furreverhome.furreverhome.entities.PetAdopter;
import com.furreverhome.furreverhome.entities.Shelter;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public interface ChatProviderService {

    String getApiKey();

    void createChatChannel(PetAdopter user1, Shelter user2, String channelId);

    void addUser(String userId, String username, String imageUrl);

    @NotNull
    String getToken(@NotNull String userId, Date expiresAt, Date issuedAt);
}
