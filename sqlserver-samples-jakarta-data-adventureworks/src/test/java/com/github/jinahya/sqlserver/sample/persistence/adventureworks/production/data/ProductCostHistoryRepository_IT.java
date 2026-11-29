package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.mapped.production.ProductCostHistoryId;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductCostHistory;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data.ProductCostHistoryRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link ProductCostHistoryRepository}.
 */
@AddBeanClasses(ProductCostHistoryRepository_.class)
class ProductCostHistoryRepository_IT
        extends
        _Repository_IT<ProductCostHistoryRepository, ProductCostHistory, ProductCostHistoryId> {

    ProductCostHistoryRepository_IT() {
        super(ProductCostHistoryRepository.class, ProductCostHistory.class,
              ProductCostHistoryId.class);
    }
}
