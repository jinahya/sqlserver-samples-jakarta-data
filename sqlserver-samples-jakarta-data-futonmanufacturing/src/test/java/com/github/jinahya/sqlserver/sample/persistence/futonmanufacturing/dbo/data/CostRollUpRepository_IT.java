package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CostRollUp;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.CostRollUpRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link CostRollUpRepository}.
 */
@AddBeanClasses(CostRollUpRepository_.class)
class CostRollUpRepository_IT
        extends _Repository_IT<CostRollUpRepository, CostRollUp, String> {

    CostRollUpRepository_IT() {
        super(CostRollUpRepository.class, CostRollUp.class, String.class);
    }
}
