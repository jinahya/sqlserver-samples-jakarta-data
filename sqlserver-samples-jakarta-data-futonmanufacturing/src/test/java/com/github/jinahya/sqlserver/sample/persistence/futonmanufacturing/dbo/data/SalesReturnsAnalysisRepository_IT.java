package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesReturnsAnalysis;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesReturnsAnalysisRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesReturnsAnalysisRepository}.
 */
@AddBeanClasses(SalesReturnsAnalysisRepository_.class)
class SalesReturnsAnalysisRepository_IT
        extends
        _Repository_IT<SalesReturnsAnalysisRepository, SalesReturnsAnalysis, Integer> {

    SalesReturnsAnalysisRepository_IT() {
        super(SalesReturnsAnalysisRepository.class, SalesReturnsAnalysis.class,
              Integer.class);
    }
}
