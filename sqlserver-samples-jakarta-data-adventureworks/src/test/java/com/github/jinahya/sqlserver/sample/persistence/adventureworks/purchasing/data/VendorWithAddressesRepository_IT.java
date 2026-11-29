package com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_IT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.VendorWithAddresses;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.data.VendorWithAddressesRepository;
import org.jboss.weld.junit5.auto.AddBeanClasses;

/**
 * The integration tests of {@link VendorWithAddressesRepository}.
 */
@AddBeanClasses(VendorWithAddressesRepository_.class)
class VendorWithAddressesRepository_IT
        extends
        _Repository_IT<VendorWithAddressesRepository, VendorWithAddresses, Integer> {

    VendorWithAddressesRepository_IT() {
        super(VendorWithAddressesRepository.class, VendorWithAddresses.class,
              Integer.class);
    }
}
