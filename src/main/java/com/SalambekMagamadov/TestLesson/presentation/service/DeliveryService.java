package com.SalambekMagamadov.TestLesson.presentation.service;

import com.SalambekMagamadov.TestLesson.domain.interractor.DeliveryInterractor;
import com.SalambekMagamadov.TestLesson.domain.repo.DeliveryRepo;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService extends DeliveryInterractor {

    public DeliveryService(DeliveryRepo repo) {
        super(repo);
    }
}
