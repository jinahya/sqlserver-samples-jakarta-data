package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesByTerritory;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesByTerritoryRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesByTerritoryRepository}.
 */
@AddBeanClasses(SalesByTerritoryRepository_.class)
class SalesByTerritoryRepository_IT
        extends _Repository_IT<SalesByTerritoryRepository, SalesByTerritory, String> {

    SalesByTerritoryRepository_IT() {
        super(SalesByTerritoryRepository.class, SalesByTerritory.class, String.class);
    }
}
