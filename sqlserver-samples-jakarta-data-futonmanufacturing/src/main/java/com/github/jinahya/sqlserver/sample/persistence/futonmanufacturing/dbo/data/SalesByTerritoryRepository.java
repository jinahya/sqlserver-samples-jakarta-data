package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesByTerritory;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesByTerritory}.
 */
@Repository
public interface SalesByTerritoryRepository
        extends _Repository<SalesByTerritory, String>,
                CrudRepository<SalesByTerritory, String> {

}
