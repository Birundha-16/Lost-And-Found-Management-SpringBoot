package com.lostandfound.service;

import com.lostandfound.model.Item;
import com.lostandfound.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    private static final AtomicInteger itemCounter = new AtomicInteger(1);

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
        itemCounter.set((int) itemRepository.count() + 1);
    }

    public Item createItem(Item item) {
        item.setItemId("ITM" + String.format("%03d", itemCounter.getAndIncrement()));
        item.setDateReported(LocalDateTime.now());
        item.setStatus("LOST".equals(item.getRole()) ? "LOST_REPORTED" : "FOUND_REPORTED");
        return itemRepository.save(item);
    }

    public Optional<Item> findByItemId(String itemId) {
        return itemRepository.findByItemId(itemId);
    }

    public List<Item> findByUserId(String userId) {
        return itemRepository.findByUserId(userId);
    }

    public List<Item> findByRole(String role) {
        return itemRepository.findByRole(role);
    }

    public List<Item> findByStatus(String status) {
        return itemRepository.findByStatus(status);
    }

    public List<Item> searchByKeyword(String keyword) {
        return itemRepository.searchByKeyword(keyword);
    }

    public List<Item> searchByLocation(String location) {
        return itemRepository.findByLocationContainingIgnoreCase(location);
    }

    public List<Item> searchByType(String type) {
        return itemRepository.findByItemTypeIgnoreCase(type);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item updateStatus(String itemId, String status, String adminId, String remarks) {
        Item item = itemRepository.findByItemId(itemId)
            .orElseThrow(() -> new RuntimeException("Item not found"));
        item.setStatus(status);
        if (adminId != null) item.setAdminId(adminId);
        if (remarks != null) item.setAdminRemarks(remarks);
        return itemRepository.save(item);
    }

    public Item updateItem(Item item) {
        return itemRepository.save(item);
    }

    public void deleteItem(String itemId) {
        itemRepository.findByItemId(itemId).ifPresent(itemRepository::delete);
    }

    public List<Item> findExpiredItems(int days) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(days);
        return itemRepository.findAll().stream()
            .filter(i -> (i.getStatus().equals("LOST_REPORTED") || i.getStatus().equals("FOUND_REPORTED"))
                && i.getDateReported().isBefore(cutoff))
            .toList();
    }

    public long countItems() { return itemRepository.count(); }
}
