package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.AdditionalContactInfo;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link AdditionalContactInfo}.
 */
@Repository
public interface AdditionalContactInfoRepository
        extends _Repository<AdditionalContactInfo, Integer>,
                CrudRepository<AdditionalContactInfo, Integer> {

}
