package com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Events;


import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;

import java.math.BigDecimal;

public record DispatchOrderCreatedEvent(



        Long SiloId,
        BigDecimal quantity,
        String unit,
        DispatchStatus diuspatchStatus


) {
}
