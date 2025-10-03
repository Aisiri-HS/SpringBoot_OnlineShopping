package net.onlineshopping.springboot.controller;

import net.onlineshopping.springboot.model.Wishlist;
import net.onlineshopping.springboot.service.WishlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlists")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) { this.wishlistService = wishlistService; }

    @GetMapping
    public List<Wishlist> getAllWishlists() { return wishlistService.getAllWishlists(); }

    @GetMapping("/{id}")
    public ResponseEntity<Wishlist> getWishlist(@PathVariable Long id) {
        return wishlistService.getWishlistById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Wishlist createWishlist(@RequestBody Wishlist wishlist) { return wishlistService.createWishlist(wishlist); }

    @DeleteMapping("/{id}")
    public void deleteWishlist(@PathVariable Long id) { wishlistService.deleteWishlist(id); }
}
