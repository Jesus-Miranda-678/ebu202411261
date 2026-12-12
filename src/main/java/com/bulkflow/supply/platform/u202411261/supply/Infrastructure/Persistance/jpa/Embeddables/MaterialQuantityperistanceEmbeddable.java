package com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Embeddables;


import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Embeddable
@Getter
@Setter
public class MaterialQuantityperistanceEmbeddable {

    @Column(name = "quantity")
    private BigDecimal quantity;

    @Column(name = "unit")
    private String unit;

    private DispatchStatus dispatchStatus;
    public MaterialQuantityperistanceEmbeddable(BigDecimal quantity, String unit) {
        this.quantity = quantity;
        this.unit = unit;
    }
}
