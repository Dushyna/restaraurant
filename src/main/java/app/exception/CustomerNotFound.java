package app.exception;

public class CustomerNotFound extends RuntimeException {
    public CustomerNotFound(Long id) {

        super(String.format("Клиент с %d не найден",id));
    }
}
