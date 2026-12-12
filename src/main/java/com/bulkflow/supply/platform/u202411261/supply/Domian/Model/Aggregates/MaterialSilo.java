package com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates;

import com.bulkflow.supply.platform.u202411261.shared.domain.model.aggregates.AbstractDomainAggregateRoot;

public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo>
{
    private Long id;
    private String SiloId;
    private String locationCode;
    private long activeOrderId;


}
