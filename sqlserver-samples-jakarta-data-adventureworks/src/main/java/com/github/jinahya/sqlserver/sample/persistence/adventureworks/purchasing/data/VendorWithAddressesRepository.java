package com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.VendorWithAddresses;
import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

/**
 * A repository for {@link VendorWithAddresses}.
 */
@Repository
public interface VendorWithAddressesRepository
        extends _Repository<VendorWithAddresses, Integer>,
                CrudRepository<VendorWithAddresses, Integer> {

}
