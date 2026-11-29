package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CustomerFulfillmentRate;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link CustomerFulfillmentRate}.
 */
@Repository
public interface CustomerFulfillmentRateRepository
        extends _Repository<CustomerFulfillmentRate, String>,
                CrudRepository<CustomerFulfillmentRate, String> {

}
