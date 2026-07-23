package com.dneumann.raben3.services;

import com.dneumann.raben3.dto.Item;
import com.dneumann.raben3.mappers.ItemMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ItemService {
    private final com.dneumann.raben3.db1.repository.ItemRepository db1Repository;
    private final com.dneumann.raben3.db2.repository.ItemRepository db2Repository;
    private final com.dneumann.raben3.db3.repository.ItemRepository db3Repository;

    public ItemService(com.dneumann.raben3.db1.repository.ItemRepository db1Repository,
                       com.dneumann.raben3.db2.repository.ItemRepository db2Repository,
                       com.dneumann.raben3.db3.repository.ItemRepository db3Repository) {
        this.db1Repository = db1Repository;
        this.db2Repository = db2Repository;
        this.db3Repository = db3Repository;
    }

    @Transactional
    public void processItem(String database, Item item) {
        switch (database) {
            case "db1" -> processOnDb1(item);
            case "db2" -> processOnDb2(item);
            case "db3" -> processOnDb3(item);
        }
    }

    private void processOnDb1(Item item) {
        if (item.getId() != null) {
            db1Repository.save(ItemMapper.itemToDb1Item(item));
        }
        Optional<com.dneumann.raben3.db1.entity.Item> db1Item = db1Repository.findById(item.getId());
        if (db1Item.isPresent()) {
            com.dneumann.raben3.db1.entity.Item dbItem = db1Item.get();
            dbItem.setName(item.getName());
            dbItem.setAmount(item.getAmount());
            db1Repository.save(dbItem);
        } else {
            db1Repository.save(ItemMapper.itemToDb1Item(item));
        }
    }

    private void processOnDb2(Item item) {
        if (item.getId() != null) {
            db2Repository.save(ItemMapper.itemToDb2Item(item));
        }
        Optional<com.dneumann.raben3.db2.entity.Item> db2Item = db2Repository.findById(item.getId());
        if (db2Item.isPresent()) {
            com.dneumann.raben3.db2.entity.Item dbItem = db2Item.get();
            dbItem.setName(item.getName());
            dbItem.setAmount(item.getAmount());
            db2Repository.save(dbItem);
        } else {
            db2Repository.save(ItemMapper.itemToDb2Item(item));
        }
    }

    private void processOnDb3(Item item) {
        if (item.getId() != null) {
            db3Repository.save(ItemMapper.itemToDb3Item(item));
        }
        Optional<com.dneumann.raben3.db3.entity.Item> db3Item = db3Repository.findById(item.getId());
        if (db3Item.isPresent()) {
            com.dneumann.raben3.db3.entity.Item dbItem = db3Item.get();
            dbItem.setName(item.getName());
            dbItem.setAmount(item.getAmount());
            db3Repository.save(dbItem);
        } else {
            db3Repository.save(ItemMapper.itemToDb3Item(item));
        }
    }
}
