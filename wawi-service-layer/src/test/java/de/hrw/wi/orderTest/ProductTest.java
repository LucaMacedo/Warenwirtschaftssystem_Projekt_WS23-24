package de.hrw.wi.orderTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Product;

public class ProductTest {
    
    private static final String PRODUCT_NAME = "Testname";
    private static final String PRODUCT_CODE = "1234567890876";
    private static final int PRODUCT_SIZE = 3;
    private static final int PRODUCT_PRICEEURO = 20;
    private static final int PRODUCT_PRICECENT = 10;
    
    private Product product;
    
    @BeforeEach
    public void setUp() {
        product = new Product();
    }

    
    @Test
    public void productName() {
        product.setName(PRODUCT_NAME);
        assertEquals(PRODUCT_NAME, product.getName());
    }
    
    @Test
    public void productCode() {
        product.setProductCode(PRODUCT_CODE);
        assertEquals(PRODUCT_CODE, product.getProductCode());
    }
    
    @Test
    public void productSize() {
        product.setSize(PRODUCT_SIZE);
        assertEquals(PRODUCT_SIZE, product.getSize());
    }
    
    @Test
    public void productPriceEuro() {
        product.setPriceEuro(PRODUCT_PRICEEURO);
        assertEquals(PRODUCT_PRICEEURO, product.getPriceEuro());
    }
    
    @Test
    public void productPriceCent() {
        product.setPriceCent(PRODUCT_PRICECENT);
        assertEquals(PRODUCT_PRICECENT, product.getPriceCent());
    }
    
    
}
