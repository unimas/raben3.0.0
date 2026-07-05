package com.dneumann.raben3.db1.repository;

import com.dneumann.raben3.db1.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
