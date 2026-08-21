import React, { useEffect, useState } from "react";
import { StreamChat } from "stream-chat";
import {
  Channel,
  ChannelHeader,
  ChannelList,
  Chat,
  LoadingIndicator,
  MessageInput,
  Thread,
  VirtualizedMessageList,
  Window,
} from "stream-chat-react";
import { readLocalStorage, saveLocalStorage } from '../../utils/helper';
import { getSingleShelter, getChatHistory } from '../../service/api/chatService';

import "stream-chat-react/dist/css/index.css";




const ShelterChat = () => {
  const [chatClient, setChatClient] = useState(null);

  const sort = { last_message_at: -1 };

  const userid = readLocalStorage("id")
  const User = JSON.parse(readLocalStorage("User"))



  const filters = {
    type: "messaging",
    // Assuming 'tag' is a custom field you've set on the channel metadata
    shelter: User.email
  };

  const initChat = async (data) => {
    const client = StreamChat.getInstance(data.apiKey);

    await client.connectUser(
      {
        id: data.userChatId,
        name: User.name,
        image: `https://ui-avatars.com/api/?name=${User.name}`,
      },
      data.token
    );

    setChatClient(client);
  };


  useEffect(() => {

    getSingleShelter(userid)
      .then(response => {
        saveLocalStorage("User", JSON.stringify(response.data));
      })
      .catch(error => {
        console.log(error);
      })

    getChatHistory(userid)
      .then(response => response.data)
      .then(data => {
        initChat(data)
      })
      .catch(error => {
        console.log(error);
      })

    // Make sure to disconnect the user when the component unmounts
    return () => {
      if (chatClient) {
        chatClient.disconnectUser();
      }
    };
  }, []);

  if (!chatClient) {
    return <LoadingIndicator />;
  }

  return (
    <Chat client={chatClient}>
      <ChannelList filters={filters} sort={sort} />
      <Channel>
        <Window>
          <ChannelHeader />
          <VirtualizedMessageList
            additionalVirtuosoProps={{
              increaseViewportBy: { top: 400, bottom: 200 },
            }}
          />
          <MessageInput />
        </Window>
        <Thread />
      </Channel>
    </Chat>
  );
};

export default ShelterChat;
