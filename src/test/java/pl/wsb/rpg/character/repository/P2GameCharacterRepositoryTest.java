package pl.wsb.rpg.character.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import pl.wsb.rpg.character.entity.GameCharacter;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2GameCharacterRepositoryTest {

    @Autowired
    private GameCharacterRepository gameCharacterRepository;

    @Test
    @DisplayName("P2 Które postacie mają co najmniej jeden wyposażony przedmiot?")
    void shouldFindCharactersWithEquippedItems() {

        // When
        List<GameCharacter> characters =
                gameCharacterRepository.findCharactersWithEquippedItems();

        // Then
        assertThat(characters)
                .extracting(GameCharacter::getCharacterName)
                .containsExactlyInAnyOrder("A", "B");

        assertThat(characters).hasSize(2);
    }
}