package com.example.isaacapp.service;

import com.example.isaacapp.dto.Item;
import com.example.isaacapp.dto.ItemResponse;
import com.example.isaacapp.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public List<ItemResponse> getAllItems() {
        log.info("전체 아이템 조회 시작");
        List<ItemResponse> responses = new ArrayList<>();
        for (Item item : itemRepository.findAll()) {
            ItemResponse dto = ItemResponse.from(item);
            if (dto != null) {
                responses.add(dto);
            }
        }
        log.info("조회 완료 - 건수: {}", responses.size());
        return responses;
    }
}