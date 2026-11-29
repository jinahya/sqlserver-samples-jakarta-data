package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SupplierPerformance;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SupplierPerformance}.
 */
@Repository
public interface SupplierPerformanceRepository
        extends _Repository<SupplierPerformance, String>,
                CrudRepository<SupplierPerformance, String> {

}
