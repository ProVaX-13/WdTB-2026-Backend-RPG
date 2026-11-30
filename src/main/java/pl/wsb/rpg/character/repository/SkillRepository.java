package pl.wsb.rpg.character.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.rpg.character.entity.Skill;
import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByGameSystem_CharacterNameOrderByBaseValueDesc(String characterName);
}