package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CostRollUp;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link CostRollUp}.
 */
@Repository
public interface CostRollUpRepository
        extends _Repository<CostRollUp, String>,
                CrudRepository<CostRollUp, String> {

}
