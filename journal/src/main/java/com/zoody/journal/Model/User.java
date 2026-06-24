package com.zoody.journal.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.zoody.journal.UtilityClasses.Email;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;


import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@Document("UserDATA")
public class User {
    @Id
    private String   id; //Mongo will automatically convert it into ObjectId
    @NonNull
    @Indexed(unique = true)
    private String   username;
     @NonNull
    @Indexed(unique = true)
    private Email email;
     @NonNull
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String   password;

    @DBRef
    private List<Journal> journals ;

    private List<String> roles;
}
