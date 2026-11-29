package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.StateProvinceCountryRegion;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data.StateProvinceCountryRegionRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link StateProvinceCountryRegionRepository}.
 */
@AddBeanClasses(StateProvinceCountryRegionRepository_.class)
class StateProvinceCountryRegionRepository_IT
        extends
        _Repository_IT<StateProvinceCountryRegionRepository, StateProvinceCountryRegion,
                Integer> {

    StateProvinceCountryRegionRepository_IT() {
        super(StateProvinceCountryRegionRepository.class, StateProvinceCountryRegion.class,
              Integer.class);
    }
}
