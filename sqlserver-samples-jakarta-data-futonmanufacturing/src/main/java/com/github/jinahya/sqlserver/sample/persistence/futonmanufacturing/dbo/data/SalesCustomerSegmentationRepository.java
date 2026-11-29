package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerSegmentation;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesCustomerSegmentation}.
 */
@Repository
public interface SalesCustomerSegmentationRepository
        extends _Repository<SalesCustomerSegmentation, Integer>,
                CrudRepository<SalesCustomerSegmentation, Integer> {

}
