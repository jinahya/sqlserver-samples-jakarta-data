package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.PersonDemographics;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link PersonDemographics}.
 */
@Repository
public interface PersonDemographicsRepository
        extends _Repository<PersonDemographics, Integer>,
                CrudRepository<PersonDemographics, Integer> {

}
