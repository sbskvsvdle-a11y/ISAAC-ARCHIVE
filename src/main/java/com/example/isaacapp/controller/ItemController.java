package com.example.isaacapp.controller;

import java.util.List;

import org.springframework.data.convert.ReadingConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.isaacapp.dto.ItemResponse;
import com.example.isaacapp.service.ItemService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ReadingConverter
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public List<ItemResponse> getItems(){
        log.info("GET /api/items 요청");
        return itemService.getAllItems();
    }
}
