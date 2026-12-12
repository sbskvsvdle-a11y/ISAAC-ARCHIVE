package com.example.isaacapp.dto;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Data
@Log4j2
@NoArgsConstructor
@AllArgsConstructor
@Table("ITEMS")
public class Item {
    
    @Id
    @Column("ITEM_ID")
    private long itemid;

    @Column("GAME_ITEM_COME")
    private Integer gameitemcome;

    @Column("NAME_KO")
    private String nameko;

    @Column("NAME_EN")
    private String nameEN;

    @Column("ITEM_TYPE")
    private String itemtype;

    @Column("QUALITY")
    private Integer queality;
    
    @Column("DESCRIPTION")
    private String description;
    
}
