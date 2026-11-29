package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.SalesPersonSalesByFiscalYears;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.SalesPersonSalesByFiscalYearsRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link SalesPersonSalesByFiscalYearsRepository}.
 */
@AddBeanClasses(SalesPersonSalesByFiscalYearsRepository_.class)
class SalesPersonSalesByFiscalYearsRepository_IT
        extends
        _Repository_IT<SalesPersonSalesByFiscalYearsRepository,
                SalesPersonSalesByFiscalYears, Integer> {

    SalesPersonSalesByFiscalYearsRepository_IT() {
        super(SalesPersonSalesByFiscalYearsRepository.class,
              SalesPersonSalesByFiscalYears.class, Integer.class);
    }
}
