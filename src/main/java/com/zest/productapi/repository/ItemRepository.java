package com.zest.productapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zest.productapi.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Integer> {

}
