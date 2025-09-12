package app.service;

import app.domain.Dish;
import app.exception.DishNotFoundException;
import app.exception.DishSaveException;
import app.exception.DishUpdateException;
import app.repository.DishRepository;

import java.util.List;

public class DishService {

    private static DishService instance;

    public final DishRepository repository = new DishRepository();

    private DishService() {

    }

    public static DishService getInstance() {
        if (instance == null) {
            instance = new DishService();
        }
        return instance;
    }

    public Dish save(Dish dish) {
        if (dish == null) {
            throw new DishSaveException("Блюдо не может быть null");
        }
        String title = dish.getTitle();

        if (title == null || title.trim().isEmpty()) {
            throw new DishSaveException("Наименование блюда не может быть пустым");

        }

        if (dish.getPrice() < 0) {
            throw new DishSaveException("Цена блюда не должна быть отрицательной");
        }
        dish.setActive(true);
        return repository.save(dish);

    }

    public List<Dish> getAllActiveDishes() {
        return repository.findAll()
                .stream()
                .filter(Dish::isActive)
                .toList();
    }

    public Dish getActiveDishById(Long id) {
        Dish dish = repository.findById(id);

        if (dish == null || !dish.isActive()) {
            throw new DishNotFoundException(id);
        }

        return dish;
    }

    public void update(Long id, double newPrice) {
        if (newPrice < 0) {
            throw new DishUpdateException("Цена блюда не должна быть отрицательной");
        }
        repository.update(id, newPrice);
    }

    public void deleteById(Long id) {
        Dish dish = getActiveDishById(id);
        dish.setActive(false);
    }

    public void deleteByTitle(String title) {
        getAllActiveDishes()
                .stream()
                .filter(x -> x.getTitle().equals(title))
                .forEach(x -> x.setActive(false));
    }

    public void restoreById(Long id) {
        Dish dish = repository.findById(id);
        if (dish == null) {
            throw new DishNotFoundException(id);
        }
        dish.setActive(true);
    }

    public int getActiveDishNumber() {
        return repository.findAll().size();

    }

    public double getActiveDishesTotalCost() {
        return repository.findAll()
                .stream()
                .mapToDouble(Dish::getPrice)
                .sum();
    }

    public double getActiveDishesAveragePrice() {
        return getAllActiveDishes()
                .stream()
                .mapToDouble(Dish::getPrice)
                .average()
                .orElse(0.0);
    }


}
