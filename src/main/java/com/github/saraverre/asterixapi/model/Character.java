package com.github.saraverre.asterixapi.model;

import lombok.*;
import org.springframework.data.annotation.Id;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Character {
    @Id
    private String id;
    private String name;
    private int age;
    private String profession;
}
