package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.PurchaseOrderStatus;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link PurchaseOrderStatus}.
 */
@Repository
public interface PurchaseOrderStatusRepository
        extends _Repository<PurchaseOrderStatus, String>,
                CrudRepository<PurchaseOrderStatus, String> {

}
