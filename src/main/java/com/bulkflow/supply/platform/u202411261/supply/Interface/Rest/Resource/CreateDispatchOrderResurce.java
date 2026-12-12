package com.bulkflow.supply.platform.u202411261.supply.Interface.Rest.Resource;

import java.math.BigDecimal;

public record CreateDispatchOrderResurce(
        Long SiloId,
        BigDecimal quantity,
        String unit
) {
}
