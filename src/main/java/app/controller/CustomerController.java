package app.controller;

import app.domain.Customer;
import app.service.CustomerService;

import java.util.List;

public class CustomerController {

    private final CustomerService service = new CustomerService();

    public Customer save(String name) {
        Customer customer = new Customer(name);
        return service.save(customer);
    }

    public List<Customer> getAll() {
        return service.getAllActiveCustomer();
    }

    public Customer getById(Long id) {
        return service.getActiveCustomerById(id);
    }

    public void update(Long id, String newName) {
        service.update(id, newName);
    }

    public void deleteById(Long id) {
        service.deleteById(id);
    }

    public void deleteByName(String name) {
        service.deleteByName(name);
    }

    public void restoreById(Long id) {
        service.restoreById(id);
    }

    public int getActiveCustomersNumber() {
        return service.getActiveCustomersNumber();
    }

    public double getCustomersDishesTotalCost(Long id) {
        return service.getCustomersDishesTotalCost(id);
    }


    public double getCustomersDishesAveragePrice(Long id) {
        return service.getCustomersDishesAveragePrice(id);
    }

    public void addDishToCustomersDishes(Long customerId, Long dishId) {
        service.addDishToCustomersDishes(customerId, dishId);
    }

    public void removeDishFromCustomerDishes(Long customerId, Long dishId) {
        service.removeDishFromCustomerDishes(customerId, dishId);
    }

    public void clearCustomersDishes(Long id) {
        service.clearCustomersDishes(id);
    }
}
