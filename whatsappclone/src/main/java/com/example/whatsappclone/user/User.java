package com.example.whatsappclone.user;


import com.example.whatsappclone.chat.Chat;
import com.example.whatsappclone.common.BaseAuditingEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="users")
@NamedQuery(name =UserConstants.FIND_USER_BY_EMAIL,
        query="SELECT u FROM User u WHERE u.email=:email"
)
@NamedQuery(name = UserConstants.FIND_ALL_USERS_EXCEPT_SELF,
            query = "SELECT u FROM User u WHERE u.id!= :publicId")
@NamedQuery(name = UserConstants.FIND_USER_BY_PUBLIC_ID ,
            query ="SELECT u FROM User u WHERE u.id= :publicId " )


public class User extends BaseAuditingEntity {
    private static final int Last_Active_INTERVAL = 5;
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDateTime lastSeen;

    @OneToMany(mappedBy = "sender")
    private List<Chat> chatAsSender;
    @OneToMany(mappedBy = "recipient")
    private List<Chat> chatAsReceiver;

    @Transient
    public boolean isUserOnline(){
        return lastSeen !=null && lastSeen.isAfter(LocalDateTime.now().minusMinutes(Last_Active_INTERVAL));
    }


}
