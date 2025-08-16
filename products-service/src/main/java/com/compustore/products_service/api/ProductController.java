package com.compustore.products_service.api;

import com.compustore.products_service.model.Product;
import com.compustore.products_service.repo.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

  private final ProductRepository repo;

  // 1) GET /api/products
  @GetMapping
  public List<Product> all() { return repo.findAll(); }

  // 2) GET /api/products/{id}
  @GetMapping("/{id}")
  public ResponseEntity<Product> one(@PathVariable Long id) {
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  // 3) POST /api/products  (ADMIN)
  @PostMapping
  public ResponseEntity<Product> create(@Valid @RequestBody Product p) {
    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));
  }

  // 4) PUT /api/products/{id} (ADMIN)
  @PutMapping("/{id}")
  public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody Product p) {
    return repo.findById(id).map(old -> {
      old.setName(p.getName());
      old.setDescription(p.getDescription());
      old.setPrice(p.getPrice());
      old.setStock(p.getStock());
      return ResponseEntity.ok(repo.save(old));
    }).orElse(ResponseEntity.notFound().build());
  }

  // 5) DELETE /api/products/{id} (ADMIN)
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
