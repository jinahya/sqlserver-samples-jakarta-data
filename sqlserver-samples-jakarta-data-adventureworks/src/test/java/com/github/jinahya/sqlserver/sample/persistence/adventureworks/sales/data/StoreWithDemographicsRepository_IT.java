package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.StoreWithDemographics;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.StoreWithDemographicsRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link StoreWithDemographicsRepository}.
 */
@AddBeanClasses(StoreWithDemographicsRepository_.class)
class StoreWithDemographicsRepository_IT
        extends
        _Repository_IT<StoreWithDemographicsRepository, StoreWithDemographics, Integer> {

    StoreWithDemographicsRepository_IT() {
        super(StoreWithDemographicsRepository.class, StoreWithDemographics.class,
              Integer.class);
    }
}
