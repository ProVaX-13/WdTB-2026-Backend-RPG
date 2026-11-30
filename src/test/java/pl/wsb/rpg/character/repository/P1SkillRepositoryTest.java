package pl.wsb.rpg.character.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.rpg.character.entity.Skill;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1SkillRepositoryTest {

    @Autowired
    private SkillRepository skillRepository;

    @Test
    @DisplayName("P1 Jakie umiejętności są dostępne w systemie gry o podanej nazwie? Od najwyższej wartości bazowej.")
    void p1SkillsInSystemOrderedByBaseValueDesc() {
        List<Skill> skills = skillRepository.findByGameSystem_SystemNameOrderByBaseValueDesc("Dungeons & Dragons");

        assertThat(skills)
                .extracting(Skill::getSkillName)
                .containsExactly("Miecze jednoręczne", "Rzucanie czarów");
    }
}