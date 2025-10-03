package net.onlineshopping.springboot.repository;

import net.onlineshopping.springboot.model.Wishlist;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class WishlistRepository {

    private final List<Wishlist> wishlists = new ArrayList<>();

    public List<Wishlist> findAll() { return wishlists; }

    public Optional<Wishlist> findById(Long id) {
        return wishlists.stream().filter(w -> w.getId().equals(id)).findFirst();
    }

    public Wishlist save(Wishlist wishlist) {
        wishlists.add(wishlist);
        return wishlist;
    }

    public void deleteById(Long id) {
        wishlists.removeIf(w -> w.getId().equals(id));
    }
}
