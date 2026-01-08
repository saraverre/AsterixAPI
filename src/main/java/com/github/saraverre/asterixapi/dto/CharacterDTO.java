package com.github.saraverre.asterixapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class CharacterDTO {
    private String name;
    private int age;
    private String profession;
}
