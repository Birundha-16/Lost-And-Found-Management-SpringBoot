package com.lostandfound.repository;

import com.lostandfound.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findByItemId(String itemId);
    List<Item> findByUserId(String userId);
    List<Item> findByRole(String role);
    List<Item> findByStatus(String status);
    List<Item> findByRoleAndUserId(String role, String userId);

    @Query("SELECT i FROM Item i WHERE LOWER(i.description) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(i.location) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Item> searchByKeyword(String keyword);

    List<Item> findByLocationContainingIgnoreCase(String location);
    List<Item> findByItemTypeIgnoreCase(String itemType);
}
