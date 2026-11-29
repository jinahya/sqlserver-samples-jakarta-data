package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesOrderBacklog;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesOrderBacklogRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesOrderBacklogRepository}.
 */
@AddBeanClasses(SalesOrderBacklogRepository_.class)
class SalesOrderBacklogRepository_IT
        extends _Repository_IT<SalesOrderBacklogRepository, SalesOrderBacklog, String> {

    SalesOrderBacklogRepository_IT() {
        super(SalesOrderBacklogRepository.class, SalesOrderBacklog.class, String.class);
    }
}
