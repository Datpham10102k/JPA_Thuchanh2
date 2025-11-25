package org.example.customermanagementstoredprocedureth1.repository;

import org.example.customermanagementstoredprocedureth1.model.Customer;

public interface ICustomerRepository {
    boolean saveWithStoredProcedure(Customer customer);
}
