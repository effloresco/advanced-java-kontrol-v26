package university.service;

import university.domain.Order;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final List<Order> repository = new ArrayList<>();

    public void save(Order order) { repository.add(order); }

    public Optional<Order> findById(long id) {
        return repository.stream().filter(o -> o.getId() == id).findFirst();
    }
}