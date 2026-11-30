package pl.wsb.rpg.character.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.rpg.character.entity.GameSystem;

public interface GameSystemRepository extends JpaRepository<GameSystem, Long> {
}