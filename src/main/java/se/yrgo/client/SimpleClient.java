package se.yrgo.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import se.yrgo.services.customers.CustomerManagementService;
import se.yrgo.domain.Customer;

import java.util.List;

public class SimpleClient {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext container = new
                ClassPathXmlApplicationContext("application.xml");

        CustomerManagementService service =
                (CustomerManagementService) container.getBean("customerManagementService");

        List<Customer> listOfCustomers = service.getAllCustomers();

        for (Customer c : listOfCustomers) {
            System.out.println(c.getCustomerId() + " - " + c.getCompanyName());
        }
    }
}