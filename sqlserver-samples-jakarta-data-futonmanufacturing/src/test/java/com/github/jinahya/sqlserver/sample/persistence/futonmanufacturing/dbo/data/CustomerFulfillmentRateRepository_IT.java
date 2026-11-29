package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CustomerFulfillmentRate;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.CustomerFulfillmentRateRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link CustomerFulfillmentRateRepository}.
 */
@AddBeanClasses(CustomerFulfillmentRateRepository_.class)
class CustomerFulfillmentRateRepository_IT
        extends
        _Repository_IT<CustomerFulfillmentRateRepository, CustomerFulfillmentRate, String> {

    CustomerFulfillmentRateRepository_IT() {
        super(CustomerFulfillmentRateRepository.class, CustomerFulfillmentRate.class,
              String.class);
    }
}
