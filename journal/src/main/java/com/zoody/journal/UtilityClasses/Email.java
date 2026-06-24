package com.zoody.journal.UtilityClasses;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.*;
import lombok.experimental.UtilityClass;


@Data
@NoArgsConstructor
public class Email {
    private String domain;
    private String specialChar;
    private String subDomain;

    @JsonCreator
    public Email(String email) { // Constructor that accepts a single string
        String[] parts = email.split("@");
        if (parts.length == 2) {
            this.domain = parts[0];
            this.specialChar = "@";
            this.subDomain = parts[1];
        } else {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    @JsonValue // Ensures MongoDB stores Email as a string
    @Override
    public String toString() {
        return domain + specialChar + subDomain;
    }

}

