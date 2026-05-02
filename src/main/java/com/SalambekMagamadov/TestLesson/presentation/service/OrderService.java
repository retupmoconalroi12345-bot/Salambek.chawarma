package com.SalambekMagamadov.TestLesson.presentation.service;

import com.SalambekMagamadov.TestLesson.domain.interractor.OrderInterractor;
import com.SalambekMagamadov.TestLesson.domain.repo.OrderRepo;
import org.springframework.stereotype.Service;

@Service
public class OrderService extends OrderInterractor {
    public OrderService(OrderRepo repo) {
        super(repo);
    }
}
