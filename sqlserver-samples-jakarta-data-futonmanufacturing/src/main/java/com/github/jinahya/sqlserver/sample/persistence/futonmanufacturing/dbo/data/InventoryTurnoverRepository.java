package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryTurnover;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link InventoryTurnover}.
 */
@Repository
public interface InventoryTurnoverRepository
        extends _Repository<InventoryTurnover, String>,
                CrudRepository<InventoryTurnover, String> {

}
