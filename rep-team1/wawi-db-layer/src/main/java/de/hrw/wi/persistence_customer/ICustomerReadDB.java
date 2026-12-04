package de.hrw.wi.persistence_customer;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import de.hrw.wi.dto.CustomerDTO;

public interface ICustomerReadDB {

    /**
     * @param id
     * @return CustomerDTO Customer by ID
     * @throws SQLException
     */
    CustomerDTO getCustomerByID(String id) throws SQLException;

    /**
     * @param prename
     * @return CustomerDTO Customer by prename
     * @throws SQLException
     */
    CustomerDTO getCustomerByPrename(String prename) throws SQLException;

    /**
     * @param lastname
     * @return CustomerDTO Customer by lastnamme
     * @throws SQLException
     */
    CustomerDTO getCustomerByLastname(String lastname) throws SQLException;

    /**
     * @param prename
     * @param lastname
     * @return CustomerDTO Customer by fullname
     * @throws SQLException
     */
    CustomerDTO getCustomerByFullname(String prename, String lastname) throws SQLException;

    /**
     * @param birthday
     * @return CustomerDTO Customer by birthday
     * @throws SQLException
     */
    CustomerDTO getCustomerByBirthday(String birthday) throws SQLException;

    /**
     * @param prename
     * @param birthday
     * @return CustomerDTO Customer by prename und birthday
     * @throws SQLException
     */
    CustomerDTO getCustomerByPrenameAndBirthday(String prename, String birthday)
            throws SQLException;

    /**
     * @param lastname
     * @param birthday
     * @return CustomerDTO Customer by lastname and birthday
     * @throws SQLException
     */
    CustomerDTO getCustomerByLastnameAndBirthday(String lastname, String birthday)
            throws SQLException;

    /**
     * @param prename
     * @param lastname
     * @param birthday
     * @return CustomerDTO Customer by fullname and birthday
     * @throws SQLException
     */
    CustomerDTO getCustomerByFullnameAndBirthday(String prename, String lastname, String birthday)
            throws SQLException;

    /**
     * @return List with all Customers
     * @throws SQLException
     */
    List<CustomerDTO> getAllCustomerList() throws SQLException;

    /**
     * @return Set with all Customers
     * @throws SQLException
     */
    Set<CustomerDTO> getAllCustomerSet() throws SQLException;

    /**
     * @param id
     * @return boolean true, if Customer ID exist
     * @throws SQLException
     */
    boolean existCustomerByID(String id) throws SQLException;

}
