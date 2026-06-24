package com.zoody.journal.Model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("Journal")
public class Journal {
    @Id
    private String id;

    @NonNull
    @Indexed(name = "user_index" , unique = false)
    private String user;

    @Indexed(unique = false)
    @NonNull
    private String title;
    private String context;



    private LocalDateTime datetime;


}

