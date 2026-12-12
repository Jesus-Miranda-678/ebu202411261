package com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Entities;

import com.bulkflow.supply.platform.u202411261.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.DispatchStatus;
import com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Embeddables.MaterialQuantityperistanceEmbeddable;
import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "DispatchOrders")
@Getter
@Setter
@NoArgsConstructor
public class DispatchOrderPersitencenEntity  extends AuditableAbstractPersistenceEntity {
    @Column(name = "dispatch_order_id", nullable = false,unique = true)
    private Long Id;

    @Column(name = "silo_id", nullable = false)
    private Long SiloId;


    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "quantity", column = @Column(name = "requested_quantity")),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_unit"))
    })
    private MaterialQuantityperistanceEmbeddable requestedQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "dispatch_status", nullable = false)
    private DispatchStatus diuspatchStatus;

}
