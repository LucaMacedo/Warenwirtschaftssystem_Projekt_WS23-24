package de.hrw.wi.customer;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Set;

import de.hrw.wi.business.Customer;

public interface ICustomerService {

    /**
     * Prüft, ob ein Kunde hinzugefügt wurde
     * 
     * @param customer
     * @return boolean true if Customer could be added
     * @throws SQLException
     */
    boolean addCustomer(Customer customer) throws SQLException;

    /**
     * Prüft, ob die Kundendaten aktualisiert worden sind
     * 
     * @param customer
     * @return boolean true if Customer could be updated
     * @throws SQLException
     */
    boolean updateCustomer(Customer customer) throws SQLException;

    /**
     * Prüft, ob ein Kunde gelöscht wurde
     * 
     * @param customer
     * @return boolean true if Customer could be deleted
     * @throws SQLException
     */
    boolean deleteCustomer(Customer customer) throws SQLException;

    /**
     * Liefert die ID vom Kunden
     * 
     * @param id
     * @return Customer with ID
     * @throws SQLException
     */
    Customer getCustomerByID(String id) throws SQLException;

    /**
     * Liefert den Vornamen vom Kunden
     * 
     * @param prename
     * @return Customer by prename
     * @throws SQLException
     */
    Customer getCustomerByPrename(String prename) throws SQLException;

    /**
     * Liefert den Nachnamen vom Kunden
     * 
     * @param lastname
     * @return Customer with lastname
     * @throws SQLException
     */
    Customer getCustomerByLastname(String lastname) throws SQLException;

    /**
     * Liefert den Vor- und Nachnamen vom Kunden
     * 
     * @param prename
     * @param lastname
     * @return Customer by fullname
     * @throws SQLException
     */
    Customer getCustomerByFullname(String prename, String lastname) throws SQLException;

    /**
     * Liefert das Geburtstdatum vom Kunden
     * 
     * @param birthday
     * @return Customer by birthday
     * @throws SQLException
     */
    Customer getCustomerByBirthday(String birthday) throws SQLException;

    /**
     * Liefert den Vornamen und den Geburtstag vom Kunden
     * 
     * @param prename
     * @param birthday
     * @return Customer by prename and birthday
     * @throws SQLException
     */
    Customer getCustomerByPrenameAndBirthday(String prename, String birthday) throws SQLException;

    /**
     * @param lastname
     * @param birthday
     * @return Customer by lastname and birthday
     * @throws SQLException
     */
    Customer getCustomerByLastnameAndBirthday(String lastname, String birthday) throws SQLException;

    /**
     * Liefert den Vornamen, Nachnamen und den Geburtstag vom Kunden
     * 
     * @param prename
     * @param lastname
     * @param birthday
     * @return Customer by fullname and birthday
     * @throws SQLException
     */
    Customer getCustomerByFullnameAndBirthday(String prename, String lastname, String birthday)
            throws SQLException;

    /**
     * Liefert eine Liste aller Kunden in der Datenbank zurück
     * 
     * @return List with all customer
     * @throws SQLException
     */
    List<Customer> getAllCustomerList() throws SQLException;

    /**
     * Liefert eine Menge aller Kunden in der Datenbank zurück
     * 
     * @return Set with all Customer
     * @throws SQLException
     */
    Set<Customer> getAllCustomerSet() throws SQLException;

    /**
     * Prüft, ob eine ID vorhanden ist
     * 
     * @param id
     * @return boolean true if Customer ID exist
     * @throws SQLException
     */
    boolean existCustomerByID(String id) throws SQLException;

    /**
     * Listet die Besten Kunden auf Top 3 absteigend nach Gesamtumsatz
     * 
     * @return Set with Customer and turnover (Gesamtumsatz)
     * @throws SQLException
     */
    Map<Customer, Double> getBestCustomerMap() throws SQLException;

}
