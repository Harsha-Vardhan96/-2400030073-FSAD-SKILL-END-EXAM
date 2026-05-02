package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService deliveryService;

    @PostMapping
    public String addDelivery(@RequestBody Delivery delivery) {
        deliveryService.add(delivery);
        return "Delivery added successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteDelivery(@PathVariable("id") int id) {
        deliveryService.delete(id);
        return "Delivery deleted successfully!";
    }
}
