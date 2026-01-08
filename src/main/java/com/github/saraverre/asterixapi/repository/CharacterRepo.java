package com.github.saraverre.asterixapi.repository;

import com.github.saraverre.asterixapi.model.Character;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CharacterRepo extends MongoRepository<Character, String> {
    Character getCharacterByName(String name);

    List<Character> findByName(String name);

    List<Character> findByProfession(String profession);

    List<Character> findByAgeLessThanEqual(int age);

    List<Character> findByProfessionAndAge(String profession, int age);
}
