package com.nt.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nt.model.Item;

@Service
public class ItemService {

    private List<Item> items = new ArrayList<>();
    private int counter = 1;

    public Item addItem(Item item) {
        item.setId(counter++);
        items.add(item);
        return item;
    }

    public Item getItemById(Integer id) {
        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}

