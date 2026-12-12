package com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates;

import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.MaterialQuantity;

import java.math.BigDecimal;

public class DispatchOrder {
    private Long id;
    private Long SiloId;
    private MaterialQuantity  requestedQuantity;


    private DispatchStatus diuspatchStatus;



    public DispatchOrder(Long id, DispatchStatus diuspatchStatus, MaterialQuantity requestedQuantity, Long siloId) {
        this.id = id;
        this.diuspatchStatus = diuspatchStatus;
        this.requestedQuantity = requestedQuantity;
        SiloId = siloId;
    }


    public DispatchOrder( Long SiloId, BigDecimal quantity, String unit, DispatchStatus dispatchStatus) {


        this.SiloId = SiloId;
        this.requestedQuantity = new MaterialQuantity(quantity, unit);
        this.diuspatchStatus = DispatchStatus.PENDING;
    }
    public DispatchOrder reconstitute(Long id ,DispatchStatus diuspatchStatus, MaterialQuantity requestedQuantity, Long siloId)
    {
        return new DispatchOrder(id, diuspatchStatus, requestedQuantity, siloId);

    }

}

