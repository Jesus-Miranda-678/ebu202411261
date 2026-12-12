package com.bulkflow.supply.platform.u202411261.supply.Appplication.Commands;

import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;

import java.math.BigDecimal;

public record CreateDispatchOrderCommand(
        Long SiloId,
        BigDecimal quantity,
        String unit,
        DispatchStatus dispatchStatus
) {
}
