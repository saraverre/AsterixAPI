package com.github.saraverre.asterixapi.controller;

import com.github.saraverre.asterixapi.dto.CharacterDTO;
import com.github.saraverre.asterixapi.model.Character;
import com.github.saraverre.asterixapi.service.CharacterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
@RequiredArgsConstructor
public class CharacterController {
    private final CharacterService characterService;

    @GetMapping
    public List<Character> getAllCharacters(@RequestParam(required = false) Integer age) {
        return characterService.getAllCharacters(age);
    }

    @GetMapping("/{id}")
    public Character getCharacterById(@PathVariable String id) {
        return characterService.getCharacterById(id);
    }

    @PostMapping
    public Character addCharacter(@RequestBody CharacterDTO dto) {
        return characterService.addCharacter(dto);
    }

    @PutMapping("/{id}")
    public Character updateCharacter(@PathVariable String id, @RequestBody CharacterDTO updated) {
        return characterService.updateCharacter(id, updated);
    }

    @DeleteMapping("/{id}")
    public void deleteCharacter(@PathVariable String id) {
        characterService.deleteCharacter(id);
    }

    @GetMapping("/average-age")
    public double getAverageAgeByProfession(@RequestParam String profession) {
        return characterService.getAverageAgeByProfession(profession);
    }
}
