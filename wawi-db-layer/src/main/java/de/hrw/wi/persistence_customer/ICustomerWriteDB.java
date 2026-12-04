package de.hrw.wi.persistence_customer;

import java.sql.SQLException;

import de.hrw.wi.dto.CustomerDTO;

public interface ICustomerWriteDB {

    /**
     * Fügt einen Kunden hinzu
     * 
     * @param customer
     * @return String Customer could be added
     * @throws SQLException
     */
    String addCustomer(CustomerDTO customer) throws SQLException;

    /**
     * Aktualisiert die Kundendaten
     * 
     * @param customer
     * @return String Customer could be updated
     * @throws SQLException
     */
    String updateCustomer(CustomerDTO customer) throws SQLException;

    /**
     * Löscht einen Kunden
     * 
     * @param customer
     * @return String Customer could be remoed
     * @throws SQLException
     */
    String removeCustomer(CustomerDTO customer) throws SQLException;

    boolean existCustomerID(String id) throws SQLException;
    
    boolean checkAddressIsUsedByID(String id) throws SQLException;
 
}
