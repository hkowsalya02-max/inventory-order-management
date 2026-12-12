package com.inventory;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository repository;
 public ProductController(ProductRepository repository){this.repository=repository;}
 public record CreateProduct(@NotBlank @Size(max=64) String sku,@NotBlank @Size(max=200) String name,@NotNull @DecimalMin("0.00") @Digits(integer=17,fraction=2) BigDecimal price,@NotNull @PositiveOrZero Integer stock){}
 public record Reservation(@NotNull @Positive Integer quantity){}
 @GetMapping public List<Product> list(){return repository.findAll();}
 @GetMapping("/{id}") public Product get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public Product create(@Valid @RequestBody CreateProduct request){
 try{return repository.saveAndFlush(new Product(request.sku(),request.name(),request.price(),request.stock()));}
 catch(DataIntegrityViolationException e){throw new ResponseStatusException(HttpStatus.CONFLICT,"Product could not be created; check SKU uniqueness");}
 }
 @PostMapping("/{id}/reserve") @Transactional
 public Product reserve(@PathVariable Long id,@Valid @RequestBody Reservation request){
 Product p=repository.lockById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));
 try{p.reserve(request.quantity());}catch(IllegalStateException e){throw new ResponseStatusException(HttpStatus.CONFLICT,e.getMessage());}
 return p;
 }
}