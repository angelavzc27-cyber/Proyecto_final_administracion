package com.example.demo1.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import com.fasterxml.jackson.annotation.JsonProperty;

@Document(collection = "Items")
public class Item {
    
    @Id
	@Field(targetType = FieldType.OBJECT_ID)
    private String id;
    @JsonProperty("nombre")
    private String name;
    @JsonProperty("precio")
    private float price;
    private int stock;
   

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public float getPrice() {
        return price;
    }
    public void setPrice(float price) {
        this.price = price;
    }
    public int getStock() {
        return stock;
    }
    public void setStockl(int stock) {
        this.stock = stock;
    }
 
    
    @Override
    public String toString() {
        return "LearningResource [id=" + id + ", name=" + name + ", price=" + price + ", stock=" + stock
                 ;
    }
}