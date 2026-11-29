package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerAnalysis;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesCustomerAnalysis}.
 */
@Repository
public interface SalesCustomerAnalysisRepository
        extends _Repository<SalesCustomerAnalysis, Integer>,
                CrudRepository<SalesCustomerAnalysis, Integer> {

}
