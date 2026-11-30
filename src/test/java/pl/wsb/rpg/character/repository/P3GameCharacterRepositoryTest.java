package pl.wsb.rpg.character.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3GameCharacterRepositoryTest {

    @Autowired
    private GameCharacterRepository gameCharacterRepository;

    @Test
    @DisplayName("P3 Jak popularne są systemy gry? Wynik: nazwa systemu, liczba postaci, średni poziom postaci, od największej liczby postaci.")
    void p3SystemPopularity() {
        List<GameCharacterRepository.SystemPopularity> result = gameCharacterRepository.findSystemPopularity();

        assertThat(result)
                .hasSize(2)
                .extracting(
                        GameCharacterRepository.SystemPopularity::getSystemName,
                        GameCharacterRepository.SystemPopularity::getCharacterCount,
                        GameCharacterRepository.SystemPopularity::getAvgLevel
                )
                .containsExactly(
                        tuple("Dungeons & Dragons", 2L, 12.0),
                        tuple("Zew Cthulhu", 1L, 7.0)
                );
    }
}