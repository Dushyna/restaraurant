package app.exception;

public class DishNotFoundException extends RuntimeException {
    public DishNotFoundException(Long id) {

        super(String.format("Блюдо с идентификатором %d не найдено", id));
    }
}
