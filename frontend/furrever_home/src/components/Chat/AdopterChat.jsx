import React, { useEffect, useState } from "react";
import { useParams } from 'react-router-dom';
import { StreamChat } from "stream-chat";
import {
  Channel,
  ChannelHeader,
  ChannelList,
  Chat,
  MessageInput,
  Thread,
  VirtualizedMessageList,
  Window
} from "stream-chat-react";
import { readLocalStorage } from '../../utils/helper';
import { getChatFrom } from '../../service/api/chatService';

import { Spinner } from "@material-tailwind/react";

import "stream-chat-react/dist/css/index.css";

const sort = { last_message_at: -1 };

const AdopterChat = () => {

  const userid = readLocalStorage("id")
  const User = JSON.parse(readLocalStorage("User"))

  const { shelterId } = useParams();

  const [chatClient, setChatClient] = useState(null);
  const [activeChannel, setActiveChannel] = useState(null);
  // Filter channels by tag
  const filters = {
    type: "messaging",
    // Assuming 'tag' is a custom field you've set on the channel metadata
    petadopter: User.email,
  };

  const initChat = async (data) => {

    const client = StreamChat.getInstance(data.apiKey);

    await client.connectUser(
      {
        id: data.userChatId,
        name: User.firstName,
        image:
          `https://ui-avatars.com/api/?name=${User.firstname}+${User.lastname}`,
      },
      data.token
    );

    setChatClient(client);
    // Join the channel by ID
    const channel = client.channel("messaging", data.channelId);

    // To watch the channel (start receiving events)
    await channel.watch();

    setChatClient(client);
    setActiveChannel(channel);
  };

  useEffect(() => {
    getChatFrom(userid, shelterId)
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

  if (!chatClient || !activeChannel) {
    return <Spinner color="green" className="flex justify-center align-middle" />;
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

export default AdopterChat;
