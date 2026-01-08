package com.github.saraverre.asterixapi.service;

import com.github.saraverre.asterixapi.dto.CharacterDTO;
import com.github.saraverre.asterixapi.model.Character;
import com.github.saraverre.asterixapi.repository.CharacterRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CharacterService {

    private final CharacterRepo characterRepo;
    private final IdService idService;

    public List<Character> getAllCharacters(Integer maxAge) {
        if (maxAge != null) {
            return characterRepo.findByAgeLessThanEqual(maxAge);
        }
        return characterRepo.findAll();
    }

    public Character getCharacterById(String id) {
        return characterRepo.findById(id).orElseThrow(() -> new RuntimeException("Character not found"));
    }

    public Character addCharacter(CharacterDTO dto) {
        Character character = new Character(idService.randomId(), dto.getName(), dto.getAge(), dto.getProfession());
        return characterRepo.save(character);
    }

    public Character updateCharacter(String id, CharacterDTO updated) {
        Character existing = characterRepo.findById(id).orElseThrow(() -> new RuntimeException("Character not found"));
        existing.setName(updated.getName());
        existing.setAge(updated.getAge());
        existing.setProfession(updated.getProfession());

        return characterRepo.save(existing);
    }

    public void deleteCharacter(String id) {
        if (!characterRepo.existsById(id)) {
            throw new RuntimeException("Character not found");
        }
        characterRepo.deleteById(id);
    }

    public double getAverageAgeByProfession(String profession) {
        List<Character> characters = characterRepo.findByProfession(profession);

        if (characters.isEmpty()) {
            throw new RuntimeException("No characters for profession: " + profession);
        }

        return characters.stream()
                .mapToInt(Character::getAge)
                .average()
                .orElse(0);
    }
}
