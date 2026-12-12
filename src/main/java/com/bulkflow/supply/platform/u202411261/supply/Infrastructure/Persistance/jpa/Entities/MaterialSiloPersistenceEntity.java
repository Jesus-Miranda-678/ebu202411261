package com.bulkflow.supply.platform.u202411261.supply.Infrastructure.Persistance.jpa.Entities;


import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.ValueObjects.MaterialQuantity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "material_silo")
@Getter
@Setter
@NoArgsConstructor
public class MaterialSiloPersistenceEntity {
    @Column(name = "id", nullable = false, unique = true)
    private Long Id;

    @Column(name = "material_silo_id", nullable = false, unique = true)
    private Long id;

    @Column(name = "silo_id", nullable = false)
    private String SiloId;
    @Column(name = "location_code", nullable = false)
    private String locationCode;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "quantity", column = @Column(name = "available_quantity")),
            @AttributeOverride(name = "unit", column = @Column(name = "available_unit"))
    })
    private MaterialQuantity avalilableQuantity;

    @Column(name = "active_order_id", nullable = false)
    private long activeOrderId;
}
