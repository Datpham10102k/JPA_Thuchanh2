package org.example.customermanagementstoredprocedureth1.service;

import org.example.customermanagementstoredprocedureth1.model.Customer;

public interface ICustomerService {
    boolean saveWithStoredProcedure(Customer customer);
}
