package net.onlineshopping.springboot.service;

import net.onlineshopping.springboot.model.Wishlist;
import net.onlineshopping.springboot.repository.WishlistRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;

    public WishlistService(WishlistRepository wishlistRepository) { this.wishlistRepository = wishlistRepository; }

    public List<Wishlist> getAllWishlists() { return wishlistRepository.findAll(); }

    public Optional<Wishlist> getWishlistById(Long id) { return wishlistRepository.findById(id); }

    public Wishlist createWishlist(Wishlist wishlist) { return wishlistRepository.save(wishlist); }

    public void deleteWishlist(Long id) { wishlistRepository.deleteById(id); }
}
