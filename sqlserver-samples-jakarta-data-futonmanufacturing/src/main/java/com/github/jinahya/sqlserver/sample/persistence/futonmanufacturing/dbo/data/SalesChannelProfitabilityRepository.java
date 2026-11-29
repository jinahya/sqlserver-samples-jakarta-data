package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesChannelProfitability;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesChannelProfitability}.
 */
@Repository
public interface SalesChannelProfitabilityRepository
        extends _Repository<SalesChannelProfitability, String>,
                CrudRepository<SalesChannelProfitability, String> {

}
