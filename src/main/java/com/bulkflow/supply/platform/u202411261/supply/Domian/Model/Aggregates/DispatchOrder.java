package com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates;

import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.MaterialQuantity;

import java.math.BigDecimal;
import java.security.PublicKey;

public class DispatchOrder {
    private Long id;
    private Long SiloId;
    private MaterialQuantity  requestedQuantity;


    private DispatchStatus diuspatchStatus;



    public DispatchOrder(DispatchStatus diuspatchStatus, MaterialQuantity requestedQuantity, Long siloId) {
        this.diuspatchStatus = diuspatchStatus;
        this.requestedQuantity = requestedQuantity;
        SiloId = siloId;
    }


    public DispatchOrder( Long SiloId, BigDecimal quantity, String unit, DispatchStatus diuspatchStatus  ) {


        this.SiloId = SiloId;
        this.requestedQuantity = new MaterialQuantity(quantity, unit);
        this.diuspatchStatus = diuspatchStatus;
    }
}

