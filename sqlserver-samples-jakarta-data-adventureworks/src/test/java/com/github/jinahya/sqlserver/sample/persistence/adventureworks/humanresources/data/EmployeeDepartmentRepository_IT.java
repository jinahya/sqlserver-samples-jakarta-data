package com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.EmployeeDepartment;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data.EmployeeDepartmentRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link EmployeeDepartmentRepository}.
 */
@AddBeanClasses(EmployeeDepartmentRepository_.class)
class EmployeeDepartmentRepository_IT
        extends _Repository_IT<EmployeeDepartmentRepository, EmployeeDepartment, Integer> {

    EmployeeDepartmentRepository_IT() {
        super(EmployeeDepartmentRepository.class, EmployeeDepartment.class, Integer.class);
    }
}
