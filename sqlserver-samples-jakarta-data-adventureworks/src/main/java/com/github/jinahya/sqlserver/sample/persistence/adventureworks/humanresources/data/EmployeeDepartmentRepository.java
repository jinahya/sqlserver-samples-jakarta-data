package com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.EmployeeDepartment;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link EmployeeDepartment}.
 */
@Repository
public interface EmployeeDepartmentRepository
        extends _Repository<EmployeeDepartment, Integer>,
                CrudRepository<EmployeeDepartment, Integer> {

}
