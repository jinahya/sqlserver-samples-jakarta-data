package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesStorePerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesStorePerformanceRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesStorePerformanceRepository}.
 */
@AddBeanClasses(SalesStorePerformanceRepository_.class)
class SalesStorePerformanceRepository_IT
        extends
        _Repository_IT<SalesStorePerformanceRepository, SalesStorePerformance, String> {

    SalesStorePerformanceRepository_IT() {
        super(SalesStorePerformanceRepository.class, SalesStorePerformance.class,
              String.class);
    }
}
