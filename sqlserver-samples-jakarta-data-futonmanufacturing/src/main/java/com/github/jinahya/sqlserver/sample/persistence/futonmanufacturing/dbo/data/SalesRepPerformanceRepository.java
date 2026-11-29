package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesRepPerformance;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesRepPerformance}.
 */
@Repository
public interface SalesRepPerformanceRepository
        extends _Repository<SalesRepPerformance, String>,
                CrudRepository<SalesRepPerformance, String> {

}
