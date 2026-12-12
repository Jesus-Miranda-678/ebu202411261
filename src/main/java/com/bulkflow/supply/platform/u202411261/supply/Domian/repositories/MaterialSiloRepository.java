package com.bulkflow.supply.platform.u202411261.supply.Domian.repositories;


import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates.MaterialSilo;

import java.util.List;

public interface MaterialSiloRepository {
    MaterialSilo save(MaterialSilo materialSilo);
    List<MaterialSilo> findAll();
}
