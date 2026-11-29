package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesRepPerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesRepPerformanceRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesRepPerformanceRepository}.
 */
@AddBeanClasses(SalesRepPerformanceRepository_.class)
class SalesRepPerformanceRepository_IT
        extends _Repository_IT<SalesRepPerformanceRepository, SalesRepPerformance, String> {

    SalesRepPerformanceRepository_IT() {
        super(SalesRepPerformanceRepository.class, SalesRepPerformance.class, String.class);
    }
}
