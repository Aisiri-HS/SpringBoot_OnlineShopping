package net.onlineshopping.springboot.repository;

import net.onlineshopping.springboot.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public List<User> findAll() { return users; }
    public Optional<User> findById(Long id) { return users.stream().filter(u -> u.getId().equals(id)).findFirst(); }
    public User save(User user) { users.add(user); return user; }
    public void deleteById(Long id) { users.removeIf(u -> u.getId().equals(id)); }
}
