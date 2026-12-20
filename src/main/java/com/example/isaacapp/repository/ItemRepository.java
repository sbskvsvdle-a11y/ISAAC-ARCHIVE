package com.example.isaacapp.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.isaacapp.dto.Item;

public interface ItemRepository extends CrudRepository<Item, Long>{
}
