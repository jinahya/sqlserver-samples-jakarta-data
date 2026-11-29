package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.PurchaseOrderStatus;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.PurchaseOrderStatusRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link PurchaseOrderStatusRepository}.
 */
@AddBeanClasses(PurchaseOrderStatusRepository_.class)
class PurchaseOrderStatusRepository_IT
        extends _Repository_IT<PurchaseOrderStatusRepository, PurchaseOrderStatus, String> {

    PurchaseOrderStatusRepository_IT() {
        super(PurchaseOrderStatusRepository.class, PurchaseOrderStatus.class, String.class);
    }
}
