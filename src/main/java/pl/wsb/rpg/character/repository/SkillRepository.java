package pl.wsb.rpg.character.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.rpg.character.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {

}