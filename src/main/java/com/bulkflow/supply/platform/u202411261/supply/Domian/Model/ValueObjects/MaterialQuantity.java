package com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects;

import java.math.BigDecimal;

public record MaterialQuantity(BigDecimal quantity, String unit) {

        public BigDecimal getQuantity() { return quantity; }
        public String getUnit() { return unit; }
}
