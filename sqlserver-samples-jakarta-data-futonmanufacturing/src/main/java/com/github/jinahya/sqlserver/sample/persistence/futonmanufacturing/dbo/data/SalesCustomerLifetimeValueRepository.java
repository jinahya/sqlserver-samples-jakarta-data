package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerLifetimeValue;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesCustomerLifetimeValue}.
 */
@Repository
public interface SalesCustomerLifetimeValueRepository
        extends _Repository<SalesCustomerLifetimeValue, Integer>,
                CrudRepository<SalesCustomerLifetimeValue, Integer> {

}
