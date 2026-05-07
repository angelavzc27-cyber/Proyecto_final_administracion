package com.example.demo1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo1.model.Item;
import com.example.demo1.repository.ItemRepository;

@Service
public class ItemService {

    @Autowired
    private ItemRepository repository;

    public List<Item> getAll() {
        return repository.findAll();
    }
}