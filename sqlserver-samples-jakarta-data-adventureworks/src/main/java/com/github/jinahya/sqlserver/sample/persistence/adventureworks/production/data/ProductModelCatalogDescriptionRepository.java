package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductModelCatalogDescription;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link ProductModelCatalogDescription}.
 */
@Repository
public interface ProductModelCatalogDescriptionRepository
        extends _Repository<ProductModelCatalogDescription, Integer>,
                CrudRepository<ProductModelCatalogDescription, Integer> {

}
