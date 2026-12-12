package com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates;

import com.bulkflow.supply.platform.u202411261.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.MaterialQuantity;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo>
{
    private Long id;
    private String SiloId;
    private String locationCode;
    private MaterialQuantity avalilableQuantity;
    private long activeOrderId;

    public MaterialSilo(String siloId, String locationCode, MaterialQuantity avalilableQuantity, long activeOrderId) {
        SiloId = siloId;
        this.locationCode = locationCode;
        this.avalilableQuantity = avalilableQuantity;
        this.activeOrderId = activeOrderId;
    }

    public MaterialSilo(String siloId, String locationCode, BigDecimal quantity, String unit) {
        SiloId = siloId;
        this.locationCode = locationCode;
        this.avalilableQuantity = new MaterialQuantity(quantity, unit);
    }


}
