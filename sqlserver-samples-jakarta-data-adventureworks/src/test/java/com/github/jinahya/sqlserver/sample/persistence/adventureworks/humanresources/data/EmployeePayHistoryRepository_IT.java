package com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.EmployeePayHistory;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.mapped.humanresources.EmployeePayHistoryId;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data.EmployeePayHistoryRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link EmployeePayHistoryRepository}.
 */
@AddBeanClasses(EmployeePayHistoryRepository_.class)
class EmployeePayHistoryRepository_IT
        extends
        _Repository_IT<EmployeePayHistoryRepository, EmployeePayHistory, EmployeePayHistoryId> {

    EmployeePayHistoryRepository_IT() {
        super(EmployeePayHistoryRepository.class, EmployeePayHistory.class,
              EmployeePayHistoryId.class);
    }
}
