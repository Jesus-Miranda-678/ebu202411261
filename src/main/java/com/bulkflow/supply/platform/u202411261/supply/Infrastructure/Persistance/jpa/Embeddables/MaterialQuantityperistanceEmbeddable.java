package com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Embeddables;


import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

@Embeddable
public class MaterialQuantityperistanceEmbeddable {

    @Column(name = "quantity")
    private BigDecimal quantity;

    @Column(name = "unit")
    private String unit;

    private DispatchStatus dispatchStatus;
}
