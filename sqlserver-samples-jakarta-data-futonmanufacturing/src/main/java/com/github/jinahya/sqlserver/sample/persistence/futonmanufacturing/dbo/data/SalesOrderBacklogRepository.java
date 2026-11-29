package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesOrderBacklog;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesOrderBacklog}.
 */
@Repository
public interface SalesOrderBacklogRepository
        extends _Repository<SalesOrderBacklog, String>,
                CrudRepository<SalesOrderBacklog, String> {

}
