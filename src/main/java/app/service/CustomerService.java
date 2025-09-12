package app.service;

import app.domain.Customer;
import app.domain.Dish;
import app.exception.CustomerNotFound;
import app.exception.CustomerSaveException;
import app.exception.CustomerUpdateException;
import app.repository.CustomerRepository;

import java.util.Iterator;
import java.util.List;

public class CustomerService {

    private final CustomerRepository repository = new CustomerRepository();
    private final DishService dishService = DishService.getInstance();

    public Customer save(Customer customer) {
        if (customer == null) {
            throw new CustomerSaveException("Клиент не может быть null");

        }
        String name = customer.getName();
        if (name == null || name.trim().isEmpty()) {
            throw new CustomerSaveException("Имя клиента не может быть пустым");
        }

        customer.setActive(true);
        return repository.save(customer);
    }

    public List<Customer> getAllActiveCustomer(){
        return repository.findAll()
                .stream()
                .filter(Customer::isActive)
                .toList();
    }

    public Customer getActiveCustomerById(Long id){
        Customer customer=repository.findById(id);
        if (customer==null|| !customer.isActive() ){
            throw new CustomerNotFound(id);
        }
        return customer;
    }

    public void update(Long id,String newName){
        Customer customer=repository.findById(id);
        if (newName==null||newName.trim().isEmpty()){
            throw new CustomerUpdateException(" Имя клиента не должно быть пустым");
        }
        repository.update(id,newName);
    }

    public void deleteById(Long id){
        Customer customer=repository.findById(id);
        customer.setActive(false);
    }

    public void deleteByName(String name){
        getAllActiveCustomer()
                .stream()
                .filter(x->x.getName().equals(name))
                .forEach(x->x.setActive(false));
    }

    public void restoreById(Long id){
        Customer customer=repository.findById(id);
        if (customer==null){
            throw new CustomerNotFound(id);
        }

        customer.setActive(true);

    }

    public int getActiveCustomersNumber(){
        return getAllActiveCustomer().size();
    }

    public double getCustomersDishesTotalCost(Long id){
        return getActiveCustomerById(id)
                .getDishes()
                .stream()
                .filter(Dish::isActive)
                .mapToDouble(x->x.getPrice())
                .sum();

    }

    public double getCustomersDishesAveragePrice(Long id){
        return getActiveCustomerById(id)
                .getDishes()
                .stream()
                .filter(Dish::isActive)
                .mapToDouble(x->x.getPrice())
                .average()
                .orElse(0.0);
    }

    public void addDishToCustomersDishes(Long customerId, Long dishesId){
        Customer customer=getActiveCustomerById(customerId);
        Dish dish=dishService.getActiveDishById(dishesId);
        customer.getDishes().add(dish);
    }

    public void removeDishFromCustomerDishes(Long customerId, Long dishId){
        Customer customer=getActiveCustomerById(customerId);
        List<Dish> dishes=customer.getDishes();
        Iterator<Dish> iterator=dishes.iterator();

        while (iterator.hasNext()){
            if (iterator.next().getId().equals(dishId)){
                iterator.remove();
                break;
            }
        }

    }

    public void clearCustomersDishes(Long id){

        getActiveCustomerById(id).getDishes().clear();
    }

}
