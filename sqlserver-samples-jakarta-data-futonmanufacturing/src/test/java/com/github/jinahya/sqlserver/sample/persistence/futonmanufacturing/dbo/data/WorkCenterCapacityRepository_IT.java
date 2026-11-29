package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.WorkCenterCapacity;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.WorkCenterCapacityRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link WorkCenterCapacityRepository}.
 */
@AddBeanClasses(WorkCenterCapacityRepository_.class)
class WorkCenterCapacityRepository_IT
        extends _Repository_IT<WorkCenterCapacityRepository, WorkCenterCapacity, String> {

    WorkCenterCapacityRepository_IT() {
        super(WorkCenterCapacityRepository.class, WorkCenterCapacity.class, String.class);
    }
}
