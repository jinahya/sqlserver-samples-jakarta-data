package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.mapped.production.ProductAndDescriptionId;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductAndDescription;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link ProductAndDescription}.
 */
@Repository
public interface ProductAndDescriptionRepository
        extends _Repository<ProductAndDescription, ProductAndDescriptionId>,
                CrudRepository<ProductAndDescription, ProductAndDescriptionId> {

}
