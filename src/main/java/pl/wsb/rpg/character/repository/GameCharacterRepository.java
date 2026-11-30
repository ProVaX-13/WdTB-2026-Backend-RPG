package pl.wsb.rpg.character.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.rpg.character.entity.GameCharacter;
import java.util.List;

public interface GameCharacterRepository extends JpaRepository<GameCharacter, Long> {

    @Query("SELECT c FROM GameCharacter c WHERE c.gameSystem.systemName = :systemName")
    List<GameCharacter> findByGameSystemCharacterName(@Param("systemName") String systemName);

    @Query("""
        SELECT DISTINCT c
        FROM CharacterItem ci
        JOIN ci.gameCharacter c
        WHERE ci.isEquipped = true
        """)
    List<GameCharacter> findCharactersWithEquippedItems();

    @Query("""
            select c.gameSystem.systemName as systemName,
                   count(c) as characterCount,
                   avg(c.characterLevel) as avgLevel
            from GameCharacter c
            group by c.gameSystem.systemName
            order by count(c) desc
            """)
    List<SystemPopularity> findSystemPopularity();

    interface SystemPopularity {
        String getSystemName();
        Long getCharacterCount();
        Double getAvgLevel();
    }
}