package com.example.whatsappclone.message;

import com.example.whatsappclone.chat.Chat;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MessageRepository extends JpaRepository<Message, String > {

    @Query(name =MessageConstants.FIND_MESSAGES_BY_CHAT_ID)
    List<Message> findMessagesByChatId(String chatId);

    @Query(name =MessageConstants.SET_MESSAGES_TO_SEEN_BY_CHAT)
    @Modifying//because we want to update sthing in the data base
     void setMessagesToSeenByChatId(@Param("childId") String chatId, @Param("newState") MessageState state);
}
