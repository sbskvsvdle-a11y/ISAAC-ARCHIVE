package com.example.isaacapp.dto;

import lombok.Builder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Data
@Builder
public class ItemResponse {

    private String itemId;
    private String gameItemcode;
    private String nameko;
    private String nameEN;
    private String itemType;
    private String quantity;
    private String description;

public static ItemResponse from(Item item) {
    log.debug("Item -> ItemResponse 변환 - itemId: {}", item.getItemid());

    return ItemResponse.builder()
            .itemId(String.valueOf(item.getItemid()))
            .gameItemcode(item.getGameitemcome() == null
                    ? null : String.valueOf(item.getGameitemcome()))
            .nameko(item.getNameko())
            .nameEN(item.getNameEN())
            .itemType(item.getItemtype())
            .quantity(item.getQueality() == null
                    ? null : String.valueOf(item.getQueality()))
            .description(item.getDescription())
            .build();
}
}
