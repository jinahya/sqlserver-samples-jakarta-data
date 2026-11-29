package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.StoreWithDemographics;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link StoreWithDemographics}.
 */
@Repository
public interface StoreWithDemographicsRepository
        extends _Repository<StoreWithDemographics, Integer>,
                CrudRepository<StoreWithDemographics, Integer> {

}
