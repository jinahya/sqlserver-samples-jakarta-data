package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryTurnover;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.InventoryTurnoverRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link InventoryTurnoverRepository}.
 */
@AddBeanClasses(InventoryTurnoverRepository_.class)
class InventoryTurnoverRepository_IT
        extends _Repository_IT<InventoryTurnoverRepository, InventoryTurnover, String> {

    InventoryTurnoverRepository_IT() {
        super(InventoryTurnoverRepository.class, InventoryTurnover.class, String.class);
    }
}
