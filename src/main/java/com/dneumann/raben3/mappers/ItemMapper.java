package com.dneumann.raben3.mappers;

import com.dneumann.raben3.dto.Item;

public class ItemMapper {
    public static com.dneumann.raben3.db1.entity.Item itemToDb1Item(Item item) {
        com.dneumann.raben3.db1.entity.Item result = new com.dneumann.raben3.db1.entity.Item();
        result.setId(item.getId());
        result.setName(item.getName());
        result.setAmount(item.getAmount());

        return result;
    }
    public static com.dneumann.raben3.db2.entity.Item itemToDb2Item(Item item) {
        com.dneumann.raben3.db2.entity.Item result = new com.dneumann.raben3.db2.entity.Item();
        result.setId(item.getId());
        result.setName(item.getName());
        result.setAmount(item.getAmount());

        return result;
    }
    public static com.dneumann.raben3.db3.entity.Item itemToDb3Item(Item item) {
        com.dneumann.raben3.db3.entity.Item result = new com.dneumann.raben3.db3.entity.Item();
        result.setId(item.getId());
        result.setName(item.getName());
        result.setAmount(item.getAmount());

        return result;
    }
}
