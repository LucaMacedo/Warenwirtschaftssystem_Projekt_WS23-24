package de.hrw.wi.persistence_address;

import java.sql.SQLException;

import de.hrw.wi.dto.AddressDTO;

public interface IAddressWriteDB {

    /**
     * Fügt einen Kunden hinzu
     * 
     * @param address
     * @return String Addrress could be added
     * @throws SQLException
     */
    String addAddress(AddressDTO address) throws SQLException;

    /**
     * Aktualisiert die Kundendaten
     * 
     * @param address
     * @return String Addrress could be updated
     * @throws SQLException
     */
    String updateAddress(AddressDTO address) throws SQLException;

    /**
     * Löscht einen Kunden
     * 
     * @param address
     * @return String Addrress could be removed
     * @throws SQLException
     */
    String removeAddress(AddressDTO address) throws SQLException;

    /**
     * Setzt die Adresse auf aktiv
     * 
     * @param address
     * @return String Addrress could be activated
     * @throws SQLException
     */
    boolean setActiveAddress(AddressDTO address) throws SQLException;

    /**
     * Setzt die Adresse auf inaktiv
     * 
     * @param address
     * @return String Addrress could be activated
     * @throws SQLException
     */
    boolean setInactiveAddress(AddressDTO address) throws SQLException;

}
