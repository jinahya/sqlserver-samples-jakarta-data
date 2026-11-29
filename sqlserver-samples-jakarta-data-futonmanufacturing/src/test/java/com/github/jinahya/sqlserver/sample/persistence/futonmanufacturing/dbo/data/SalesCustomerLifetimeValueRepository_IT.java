package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerLifetimeValue;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesCustomerLifetimeValueRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesCustomerLifetimeValueRepository}.
 */
@AddBeanClasses(SalesCustomerLifetimeValueRepository_.class)
class SalesCustomerLifetimeValueRepository_IT
        extends
        _Repository_IT<SalesCustomerLifetimeValueRepository, SalesCustomerLifetimeValue,
                Integer> {

    SalesCustomerLifetimeValueRepository_IT() {
        super(SalesCustomerLifetimeValueRepository.class, SalesCustomerLifetimeValue.class,
              Integer.class);
    }
}
