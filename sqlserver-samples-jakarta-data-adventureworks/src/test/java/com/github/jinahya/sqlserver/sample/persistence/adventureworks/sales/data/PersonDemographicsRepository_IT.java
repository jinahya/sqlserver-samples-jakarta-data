package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.PersonDemographics;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.PersonDemographicsRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link PersonDemographicsRepository}.
 */
@AddBeanClasses(PersonDemographicsRepository_.class)
class PersonDemographicsRepository_IT
        extends _Repository_IT<PersonDemographicsRepository, PersonDemographics, Integer> {

    PersonDemographicsRepository_IT() {
        super(PersonDemographicsRepository.class, PersonDemographics.class, Integer.class);
    }
}
