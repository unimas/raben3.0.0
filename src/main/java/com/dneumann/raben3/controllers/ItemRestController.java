package com.dneumann.raben3.controllers;

import com.dneumann.raben3.dto.Item;
import com.dneumann.raben3.services.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/item")
public class ItemRestController {
    private final ItemService service;

    public ItemRestController(ItemService service) {
        this.service = service;
    }

    @PostMapping("/{db}")
    public ResponseEntity processItem(@PathVariable String db, @RequestBody Item item) {
        service.processItem(db, item);
        return ResponseEntity.ok().build();
    }
}
