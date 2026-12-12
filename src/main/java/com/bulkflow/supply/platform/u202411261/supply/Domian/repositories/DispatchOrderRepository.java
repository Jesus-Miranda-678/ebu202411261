package com.bulkflow.supply.platform.u202411261.supply.Domian.repositories;

import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;

public interface DispatchOrderRepository {
    DispatchStatus save(DispatchStatus dispatchStatus);
}
