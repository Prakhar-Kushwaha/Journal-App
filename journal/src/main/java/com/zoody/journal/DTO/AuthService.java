package com.zoody.journal.DTO;


import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
@Setter
@Service
public class AuthService {
    @NonNull
    private String username;
    @NonNull
    private String pass;
}
