package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.StateProvinceCountryRegion;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link StateProvinceCountryRegion}.
 */
@Repository
public interface StateProvinceCountryRegionRepository
        extends _Repository<StateProvinceCountryRegion, Integer>,
                CrudRepository<StateProvinceCountryRegion, Integer> {

}
