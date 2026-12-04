package de.hrw.wi.persistence_product;

import java.sql.SQLException;

import de.hrw.wi.dto.ProductDTO;

public interface IProductReadDB {

    ProductDTO getProductByID(String id) throws SQLException;
    
}
