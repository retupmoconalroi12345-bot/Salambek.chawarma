package com.SalambekMagamadov.TestLesson.domain.repo;

import com.SalambekMagamadov.TestLesson.domain.model.Delivery;
import com.SalambekMagamadov.TestLesson.domain.model.IDelivery;

public interface DeliveryRepo {
    IDelivery saveDelivery(IDelivery delivery);
    IDelivery updateDelivery(IDelivery delivery);
    IDelivery getDeliveryById(Long id);

}
