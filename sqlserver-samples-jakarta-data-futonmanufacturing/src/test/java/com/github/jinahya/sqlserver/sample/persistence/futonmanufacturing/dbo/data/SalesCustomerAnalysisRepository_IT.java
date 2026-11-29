package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerAnalysis;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesCustomerAnalysisRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesCustomerAnalysisRepository}.
 */
@AddBeanClasses(SalesCustomerAnalysisRepository_.class)
class SalesCustomerAnalysisRepository_IT
        extends
        _Repository_IT<SalesCustomerAnalysisRepository, SalesCustomerAnalysis, Integer> {

    SalesCustomerAnalysisRepository_IT() {
        super(SalesCustomerAnalysisRepository.class, SalesCustomerAnalysis.class,
              Integer.class);
    }
}
