package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesProductPerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesProductPerformanceRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesProductPerformanceRepository}.
 */
@AddBeanClasses(SalesProductPerformanceRepository_.class)
class SalesProductPerformanceRepository_IT
        extends
        _Repository_IT<SalesProductPerformanceRepository, SalesProductPerformance, String> {

    SalesProductPerformanceRepository_IT() {
        super(SalesProductPerformanceRepository.class, SalesProductPerformance.class,
              String.class);
    }
}
