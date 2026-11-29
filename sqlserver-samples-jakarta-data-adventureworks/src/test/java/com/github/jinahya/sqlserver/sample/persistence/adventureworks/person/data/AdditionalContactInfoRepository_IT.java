package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.AdditionalContactInfo;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data.AdditionalContactInfoRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link AdditionalContactInfoRepository}.
 */
@AddBeanClasses(AdditionalContactInfoRepository_.class)
class AdditionalContactInfoRepository_IT
        extends
        _Repository_IT<AdditionalContactInfoRepository, AdditionalContactInfo, Integer> {

    AdditionalContactInfoRepository_IT() {
        super(AdditionalContactInfoRepository.class, AdditionalContactInfo.class,
              Integer.class);
    }
}
