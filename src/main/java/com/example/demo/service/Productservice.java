package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Product;

public interface Productservice {
List<Product> getall();
Product getbyid(int id);

List<Product> getbycategory(String category);
}
