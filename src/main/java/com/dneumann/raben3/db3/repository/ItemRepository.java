package com.dneumann.raben3.db3.repository;

import com.dneumann.raben3.db3.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
