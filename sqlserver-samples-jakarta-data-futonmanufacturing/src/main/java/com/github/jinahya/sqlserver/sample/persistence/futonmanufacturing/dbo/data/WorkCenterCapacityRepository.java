package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.WorkCenterCapacity;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link WorkCenterCapacity}.
 */
@Repository
public interface WorkCenterCapacityRepository
        extends _Repository<WorkCenterCapacity, String>,
                CrudRepository<WorkCenterCapacity, String> {

}
