package ua.project.restaurant.service;

import ua.project.restaurant.model.InventoryItem;
import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private List<InventoryItem> inventory = new ArrayList<>();

    public void addItem(InventoryItem item) {
        inventory.add(item);
    }
}
