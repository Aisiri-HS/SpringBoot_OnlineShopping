package net.onlineshopping.springboot.repository;

import net.onlineshopping.springboot.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {

    private final List<Order> orders = new ArrayList<>();

    public List<Order> findAll() { return orders; }

    public Optional<Order> findById(Long id) {
        return orders.stream().filter(o -> o.getId().equals(id)).findFirst();
    }

    public Order save(Order order) {
        orders.add(order);
        return order;
    }

    public void deleteById(Long id) {
        orders.removeIf(o -> o.getId().equals(id));
    }
}
