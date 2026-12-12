package com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Assemblers;

import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.MaterialQuantity;
import com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Embeddables.MaterialQuantityperistanceEmbeddable;
import com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Entities.DispatchOrderPersitencenEntity;


public final class DispatchOrderAssembler {

    public static DispatchOrder toDomainFromPersistence(DispatchOrderPersitencenEntity entity) {
        if (entity == null) return null;
        return DispatchOrder.reconstitute(
               entity.getId(), entity.getDiuspatchStatus(),
              toDomainFromPersistence(entity.getRequestedQuantity()),

                entity.getSiloId()
        );
    }

    public static DispatchOrderPersitencenEntity toPersistenceFromDomain(DispatchOrder profile) {
        var entity = new DispatchOrderPersitencenEntity();
        entity.setId(profile.getId());
        entity.setDiuspatchStatus(profile.getDiuspatchStatus());
        entity.setRequestedQuantity(toPersistenceFromDomain(profile.getRequestedQuantity()));
        entity.setSiloId(profile.getSiloId());
        return entity;
    }

    private static MaterialQuantity toDomainFromPersistence(MaterialQuantityperistanceEmbeddable value) {
        return value == null ? null : new MaterialQuantity(value.getQuantity(), value.getUnit());
    }
    private static MaterialQuantityperistanceEmbeddable toPersistenceFromDomain(MaterialQuantity value) {
        return value == null ? null : new MaterialQuantityperistanceEmbeddable(value.getQuantity(), value.getUnit());
    }
}
