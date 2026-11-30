package pl.wsb.rpg.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.rpg.inventory.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}