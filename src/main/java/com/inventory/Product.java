package com.inventory;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=64) private String sku;
 @Column(nullable=false,length=200) private String name;
 @Column(nullable=false,precision=19,scale=2) private BigDecimal price;
 @Column(nullable=false) private int stock;
 @Version private Long version;
 protected Product() {}
 public Product(String sku,String name,BigDecimal price,int stock){this.sku=sku;this.name=name;this.price=price;this.stock=stock;}
 public Long getId(){return id;} public String getSku(){return sku;} public String getName(){return name;} public BigDecimal getPrice(){return price;} public int getStock(){return stock;}
 public void reserve(int quantity){if(quantity<=0)throw new IllegalArgumentException("Quantity must be positive");if(quantity>stock)throw new IllegalStateException("Insufficient stock");stock-=quantity;}
}