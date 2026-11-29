package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesProductPerformance;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesProductPerformance}.
 */
@Repository
public interface SalesProductPerformanceRepository
        extends _Repository<SalesProductPerformance, String>,
                CrudRepository<SalesProductPerformance, String> {

}
