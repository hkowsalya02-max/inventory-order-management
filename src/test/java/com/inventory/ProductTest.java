package com.inventory;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class ProductTest {
 @Test void reservesAvailableStock(){Product p=new Product("A","Item",BigDecimal.ONE,10);p.reserve(4);assertEquals(6,p.getStock());}
 @Test void rejectsOverselling(){Product p=new Product("A","Item",BigDecimal.ONE,2);assertThrows(IllegalStateException.class,()->p.reserve(3));assertEquals(2,p.getStock());}
 @Test void rejectsNonPositiveQuantity(){Product p=new Product("A","Item",BigDecimal.ONE,2);assertThrows(IllegalArgumentException.class,()->p.reserve(0));}
}