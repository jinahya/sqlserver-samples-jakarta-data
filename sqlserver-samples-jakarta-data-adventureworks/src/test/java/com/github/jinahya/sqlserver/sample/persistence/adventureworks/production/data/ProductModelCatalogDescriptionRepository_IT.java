package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductModelCatalogDescription;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data.ProductModelCatalogDescriptionRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link ProductModelCatalogDescriptionRepository}.
 */
@AddBeanClasses(ProductModelCatalogDescriptionRepository_.class)
class ProductModelCatalogDescriptionRepository_IT
        extends
        _Repository_IT<ProductModelCatalogDescriptionRepository,
                ProductModelCatalogDescription, Integer> {

    ProductModelCatalogDescriptionRepository_IT() {
        super(ProductModelCatalogDescriptionRepository.class,
              ProductModelCatalogDescription.class, Integer.class);
    }
}
