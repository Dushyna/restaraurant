package app.controller;

import app.domain.Dish;
import app.service.DishService;

import java.util.List;

public class DishController {

    private final DishService service = DishService.getInstance();

    public Dish save(String title, double price) {
        Dish dish = new Dish(title, price);
        return service.save(dish);
    }

    public List<Dish> getAll() {
        return service.getAllActiveDishes();
    }

    public Dish getById(Long id) {
        return service.getActiveDishById(id);
    }

    public void update(Long id, double newPrice) {
        service.update(id, newPrice);
    }

    public void deleteById(Long id) {
        service.deleteById(id);
    }

    public void deleteByTitle(String title) {
        service.deleteByTitle(title);
    }

    public void restoreById(Long id) {
        service.restoreById(id);
    }

    public int getActiveDishNumber() {
        return service.getActiveDishNumber();
    }

    public double getActiveDishesTotalCost() {
        return service.getActiveDishesTotalCost();
    }

    public double getActiveDishesAveragePrice() {
        return service.getActiveDishesAveragePrice();
    }

}

