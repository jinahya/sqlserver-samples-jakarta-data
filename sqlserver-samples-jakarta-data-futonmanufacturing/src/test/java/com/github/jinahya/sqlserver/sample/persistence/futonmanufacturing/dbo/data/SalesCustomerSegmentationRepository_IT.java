package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerSegmentation;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesCustomerSegmentationRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesCustomerSegmentationRepository}.
 */
@AddBeanClasses(SalesCustomerSegmentationRepository_.class)
class SalesCustomerSegmentationRepository_IT
        extends
        _Repository_IT<SalesCustomerSegmentationRepository, SalesCustomerSegmentation,
                Integer> {

    SalesCustomerSegmentationRepository_IT() {
        super(SalesCustomerSegmentationRepository.class, SalesCustomerSegmentation.class,
              Integer.class);
    }
}
