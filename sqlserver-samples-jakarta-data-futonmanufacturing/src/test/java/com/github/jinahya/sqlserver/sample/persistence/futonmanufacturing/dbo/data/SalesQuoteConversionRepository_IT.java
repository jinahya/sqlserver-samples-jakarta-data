package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesQuoteConversion;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesQuoteConversionRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesQuoteConversionRepository}.
 */
@AddBeanClasses(SalesQuoteConversionRepository_.class)
class SalesQuoteConversionRepository_IT
        extends
        _Repository_IT<SalesQuoteConversionRepository, SalesQuoteConversion, String> {

    SalesQuoteConversionRepository_IT() {
        super(SalesQuoteConversionRepository.class, SalesQuoteConversion.class,
              String.class);
    }
}
