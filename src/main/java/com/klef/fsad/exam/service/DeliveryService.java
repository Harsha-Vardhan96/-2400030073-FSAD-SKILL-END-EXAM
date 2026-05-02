package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repo.DeliveryRepo;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepo deliveryRepo;

    public Delivery add(Delivery d) {
        return deliveryRepo.save(d);
    }

    public void delete(int id) {
        deliveryRepo.deleteById(id);
    }
}
