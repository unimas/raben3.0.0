package com.dneumann.raben3.db1.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="items")
@Data
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @Column(name="item_name", unique = true)
    private String name;
    @Column(name="amount")
    private Integer amount;
}
