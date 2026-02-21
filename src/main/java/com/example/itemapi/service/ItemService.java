package com.example.itemapi.service;

import com.example.itemapi.model.Item;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    private List<Item> itemList = new ArrayList<>();

    // Add Item
    public Item addItem(Item item) {
        itemList.add(item);
        return item;
    }

    // Get Item by ID
    public Item getItemById(int id) {
        for (Item item : itemList) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}