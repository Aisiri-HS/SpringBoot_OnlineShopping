package net.onlineshopping.springboot.model;

import java.util.List;

public class Order {

    private Long id;
    private User user;
    private List<Product> products;
    private String orderDate; // simple String for date

    public Order() {
    }

    public Order(Long id, User user, List<Product> products, String orderDate) {
        this.id = id;
        this.user = user;
        this.products = products;
        this.orderDate = orderDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }

    public String getOrderDate() { return orderDate; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }
}
