package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.mapped.production.ProductAndDescriptionId;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductAndDescription;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data.ProductAndDescriptionRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link ProductAndDescriptionRepository}.
 */
@AddBeanClasses(ProductAndDescriptionRepository_.class)
class ProductAndDescriptionRepository_IT
        extends
        _Repository_IT<ProductAndDescriptionRepository, ProductAndDescription,
                ProductAndDescriptionId> {

    ProductAndDescriptionRepository_IT() {
        super(ProductAndDescriptionRepository.class, ProductAndDescription.class,
              ProductAndDescriptionId.class);
    }
}
