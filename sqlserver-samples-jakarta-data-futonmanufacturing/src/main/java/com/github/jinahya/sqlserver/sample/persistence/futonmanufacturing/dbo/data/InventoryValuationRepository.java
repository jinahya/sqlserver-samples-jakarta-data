package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryValuation;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link InventoryValuation}.
 */
@Repository
public interface InventoryValuationRepository
        extends _Repository<InventoryValuation, String>,
                CrudRepository<InventoryValuation, String> {

}
