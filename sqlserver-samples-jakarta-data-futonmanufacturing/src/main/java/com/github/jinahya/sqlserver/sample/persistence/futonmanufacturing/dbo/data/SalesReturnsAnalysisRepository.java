package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesReturnsAnalysis;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesReturnsAnalysis}.
 */
@Repository
public interface SalesReturnsAnalysisRepository
        extends _Repository<SalesReturnsAnalysis, Integer>,
                CrudRepository<SalesReturnsAnalysis, Integer> {

}
