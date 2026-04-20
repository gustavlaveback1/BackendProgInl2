package se.yrgo.services.customers;

import se.yrgo.dataaccess.CustomerDao;
import se.yrgo.dataaccess.RecordNotFoundException;
import se.yrgo.domain.Customer;

public class CustomerManagementServiceProductionImpl implements CustomerManagementService {

    private final CustomerDao dao;

    public CustomerManagementServiceProductionImpl(CustomerDao dao) {
        this.dao = dao;
    }

    @Override
    public Customer getCustomer(String id) {
        try {
            return dao.getById(id);
        } catch (RecordNotFoundException e) {
            throw new CustomerNotFoundException();
        }
    }
}