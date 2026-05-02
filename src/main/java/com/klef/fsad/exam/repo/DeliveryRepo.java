package com.klef.fsad.exam.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.Delivery;

public interface DeliveryRepo extends JpaRepository<Delivery, Integer> {
}
