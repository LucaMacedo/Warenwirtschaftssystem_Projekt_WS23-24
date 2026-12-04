package de.hrw.wi.dtotest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.ProductDTO;



class ProductDTOTest {

    private final static String DESCRIPTION = "RandomBeschreibung";
    private final static int    PRICEEURO = 4;
    private final static int    PRICECENT = 2;
    private final static String    ID = "8806085948587";
    private final static int    SIZE = 5;

    ProductDTO product = new ProductDTO(ID, DESCRIPTION, PRICEEURO, PRICECENT);
    ProductDTO product2 = new ProductDTO(ID, DESCRIPTION, PRICEEURO, PRICECENT, SIZE);


    @Test
    void getProductID() {
        assertEquals(ID, product.getProductID());
    }
    
    @Test
    void setDescriptionTest() {
        product.setDescription(DESCRIPTION);
        assertEquals(DESCRIPTION, product.getDescription());
    }
    
    @Test
    void setPriceEuroTest() {
        product.setPriceEuro(PRICEEURO);
        assertEquals(PRICEEURO, product.getPriceEuro());
    }
    
    @Test
    void setPriceCentTest() {
        product.setPriceCent(PRICECENT);
        assertEquals(PRICECENT, product.getPriceCent());
    }

    @Test
    void setSizeTest() {
        product2.setSize(SIZE);
        assertEquals(SIZE, product2.getSize());
    } 
 
}
