package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SupplierPerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SupplierPerformanceRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SupplierPerformanceRepository}.
 */
@AddBeanClasses(SupplierPerformanceRepository_.class)
class SupplierPerformanceRepository_IT
        extends _Repository_IT<SupplierPerformanceRepository, SupplierPerformance, String> {

    SupplierPerformanceRepository_IT() {
        super(SupplierPerformanceRepository.class, SupplierPerformance.class, String.class);
    }
}
