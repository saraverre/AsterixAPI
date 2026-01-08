package com.github.saraverre.asterixapi.service;

import com.github.saraverre.asterixapi.dto.CharacterDTO;
import com.github.saraverre.asterixapi.model.Character;
import com.github.saraverre.asterixapi.repository.CharacterRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CharacterServiceTest {

    @Mock
    private CharacterRepo characterRepo;

    @Mock
    private IdService idService;

    @InjectMocks
    private CharacterService characterService;

    @Test
    void getAllCharacters_shouldReturnAllCharacters_whenAgeIsNull() {
        Character character1 = new Character("1", "First", 20, "Character");
        Character character2 = new Character("2", "Second", 25, "Character");
        Character character3 = new Character("3", "Third", 30, "Character");
        List<Character> responseCharacters= List.of(character1, character2, character3);

        when(characterRepo.findAll()).thenReturn(responseCharacters);

        List<Character> actual = characterService.getAllCharacters(null);

        assertThat(actual).isEqualTo(responseCharacters);
        verify(characterRepo, never()).findByAgeLessThanEqual(anyInt());
    }

    @Test
    void getAllCharacters_shouldReturnEmptyList_whenNoCharacters() {
        List<Character> characters = List.of();

        when(characterRepo.findAll()).thenReturn(characters);

        List<Character> actual = characterService.getAllCharacters(null);

        assertThat(actual).isEqualTo(characters);
        verify(characterRepo, never()).findByAgeLessThanEqual(anyInt());
    }

    @Test
    void getAllCharacters_shouldReturnFilteredCharacters_whenCalledWithFilter() {
        Character character1 = new Character("1", "First", 20, "Character");
        Character character2 = new Character("2", "Second", 25, "Character");
        List<Character> characters = Arrays.asList(character1, character2);

        when(characterRepo.findByAgeLessThanEqual(25)).thenReturn(characters);

        List<Character> actual = characterService.getAllCharacters(25);

        assertThat(actual).isEqualTo(characters);
        verify(characterRepo, never()).findAll();
        verify(characterRepo, times(1)).findByAgeLessThanEqual(25);
    }

    @Test
    void getCharacterById_shouldReturnCharacter_whenCharacterExists() {
        Character character1 = new Character("1", "First", 20, "Character");
        Optional<Character> repoResponse = Optional.of(character1);
        when(characterRepo.findById("1")).thenReturn(repoResponse);

        Character actual = characterService.getCharacterById("1");

        assertThat(actual).isEqualTo(character1);
        verify(characterRepo, times(1)).findById("1");
    }

    @Test
    void getCharacterById_shouldThrowException_whenCharacterNotFound() {
        when(characterRepo.findById("1")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> characterService.getCharacterById("1"));
        verify(characterRepo, times(1)).findById("1");
    }

    @Test
    void addCharacter_shouldReturnNewCharacter_whenSuccessful() {
        when(idService.randomId()).thenReturn("1");
        when(characterRepo.save(any(Character.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Character actual = characterService.addCharacter(new CharacterDTO("First", 20, "Character"));

        assertThat(actual.getId()).isEqualTo("1");
        assertThat(actual.getName()).isEqualTo("First");
        assertThat(actual.getAge()).isEqualTo(20);
        assertThat(actual.getProfession()).isEqualTo("Character");

        verify(idService, times(1)).randomId();
        verify(characterRepo, times(1)).save(any(Character.class));
    }

    @Test
    void updateCharacter_shouldReturnUpdatedCharacter_whenSuccessful() {
        Character character1 = new Character("1", "First", 20, "Character");
        CharacterDTO toUpdateCharacter = new CharacterDTO("Updated", 25, "Warrior");

        when(characterRepo.findById("1")).thenReturn(Optional.of(character1));

        Character actual = characterService.updateCharacter("1", toUpdateCharacter);


    }

    @Test
    void deleteCharacter() {
    }

    @Test
    void getAverageAgeByProfession() {
    }
}