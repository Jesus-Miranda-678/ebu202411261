package com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Assemblers;

import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Entities.DispatchOrderPersitencenEntity;


public final class DispatchOrderAssembler {

    public static DispatchOrder toDomainFromPersistence(DispatchOrderPersitencenEntity entity) {
        if (entity == null) return null;
        return DispatchOrder.reconstitute(
                entity.getId(),
                toDomainFromPersistence(entity.getName()),
                entity.getEmailAddress(),
                toDomainFromPersistence(entity.getStreetAddress()));
    }

    public static ProfilePersistenceEntity toPersistenceFromDomain(Profile profile) {
        var entity = new ProfilePersistenceEntity();
        entity.setId(profile.getId());
        entity.setName(toPersistenceFromDomain(profile.getName()));
        entity.setEmailAddress(profile.getEmailAddressValue());
        entity.setStreetAddress(toPersistenceFromDomain(profile.getStreetAddressValue()));
        return entity;
    }

}
