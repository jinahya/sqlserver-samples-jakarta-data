package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesStorePerformance;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesStorePerformance}.
 */
@Repository
public interface SalesStorePerformanceRepository
        extends _Repository<SalesStorePerformance, String>,
                CrudRepository<SalesStorePerformance, String> {

}
