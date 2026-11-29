package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesQuoteConversion;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link SalesQuoteConversion}.
 */
@Repository
public interface SalesQuoteConversionRepository
        extends _Repository<SalesQuoteConversion, String>,
                CrudRepository<SalesQuoteConversion, String> {

}
