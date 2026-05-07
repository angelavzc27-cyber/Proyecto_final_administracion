package com.example.demo1.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo1.model.Item;

public interface ItemRepository extends MongoRepository<Item, String> {
    
}
