package de.hrw.wi.persistence_customer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.RealDatabase;
import de.hrw.wi.persistence_address.AddressReadDB;
import de.hrw.wi.persistence_address.AddressWriteDB;
import de.hrw.wi.persistence_address.IAddressReadDB;
import de.hrw.wi.persistence_address.IAddressWriteDB;

public class CustomerWriteDB extends RealDatabase implements ICustomerWriteDB {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private static final String UNVALID_OBJECT = "Operation Failed Unvalid Object by function: ";
    private static final String UNVALID_ID = "Operation Failed Unvalid ID by function: ";
    private static final String ADD_FAIL = "Add Customer failed";
    private static final String ADD_FAIL_WRONG_ID = "Cannot Add Customer: This ID is not allowed";
    private static final String UPDATE_FAIL = "Update Customer failed";
    private static final String REMOVE_FAIL = "Remove Customer failed";

    private ICustomerReadDB customerRead;
    private IAddressReadDB addressReadDB;
    private IAddressWriteDB addressWriteDB;

    public CustomerWriteDB() {
        customerRead    = new CustomerReadDB();
        addressReadDB   = new AddressReadDB();
        addressWriteDB  = new AddressWriteDB();
    }

    @Override
    public String addCustomer(CustomerDTO customer) throws SQLException {

        if (customer != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = "INSERT INTO CUSTOMER VALUES("
                    + "?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            String id = null;

            if (customer.getCustomerID() != null && !customer.getCustomerID().equals("")
                    && customer.getCustomerID().length() == 11) {
                if (!existCustomerID(customer.getCustomerID())) {
                    id = customer.getCustomerID();
                } else {
                    id = getUniqueCustomerID();
                    //System.out.println("Customer ID alredy exist a new Id was generated: "
                    //        + id);
                }
            } else if (customer.getCustomerID() == null || customer.getCustomerID().equals("")) {
                id = getUniqueCustomerID();
            } else {
                throw new PersistenceException(ADD_FAIL_WRONG_ID);
            }

            String addressID = addressWriteDB.updateAddress(customer.getAdresse());

            if (addressID == null) {
                addressID = "";
            }

            statement.setString(1, id);
            statement.setString(2, customer.getCustomerPrename());
            statement.setString(3, customer.getCustomerLastname());
            statement.setString(4, customer.getGender());
            statement.setString(5, customer.getCustomerBirthday());
            statement.setString(6, addressID);
            statement.setString(7, customer.getContact().getCustomerEMail());
            statement.setString(8, customer.getContact().getCustomerPhone());
            statement.setString(9, customer.getActive());

            int response = executePreparedStatementsUpdate(connection, Arrays.asList(statement));

            safeClose(connection);

            if (response == 0) {
                throw new PersistenceException(ADD_FAIL);
            } else {
                return id;
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }

    }

    @Override
    public String updateCustomer(CustomerDTO customer) throws SQLException {

        if (customer != null) {

            if (customer.getCustomerID() != null && !customer.getCustomerID().equals("")) {

                if (!customerRead.existCustomerByID(customer.getCustomerID())) {
                    return addCustomer(customer);
                } else {

                    String addressID;

                    if (addressReadDB.existAddressByID(customer.getAdresse().getAddressID())) {
                        addressID = addressWriteDB.updateAddress(customer.getAdresse());
                    } else {
                        addressID = addressWriteDB.addAddress(customer.getAdresse());
                    }

                    Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    String query = "UPDATE CUSTOMER SET"
                            + " prename = ?,"
                            + " lastname = ?,"
                            + " gender = ?,"
                            + " birthdate = ?,"
                            + " address = ?,"
                            + " email = ?,"
                            + " phone = ?,"
                            + " active = ?"
                            + " WHERE customerId = ?";

                    PreparedStatement statement = connection.prepareStatement(query);

                    statement.setString(1, customer.getCustomerPrename());
                    statement.setString(2, customer.getCustomerLastname());
                    statement.setString(3, customer.getGender());
                    statement.setString(4, customer.getCustomerBirthday());
                    statement.setString(5, addressID);
                    statement.setString(6, customer.getContact().getCustomerEMail());
                    statement.setString(7, customer.getContact().getCustomerPhone());
                    statement.setString(8, customer.getActive());
                    statement.setString(9, customer.getCustomerID());

                    int response =
                            executePreparedStatementsUpdate(connection, Arrays.asList(statement));

                    safeClose(connection);

                    if (response == 0) {
                        throw new PersistenceException(UPDATE_FAIL);
                    } else {
                        return customer.getCustomerID();
                    }

                }

            } else {
                throw new PersistenceException(UNVALID_ID
                        + "updateCustomer");
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }

    }

    @Override
    public String removeCustomer(CustomerDTO customer) throws SQLException {

        if (customer != null) {

            if (customer.getCustomerID() != null && !customer.getCustomerID().equals("")) {

                if (addressReadDB.existAddressByID(customer.getAdresse().getAddressID())
                        && !checkAddressIsUsedByID(customer.getAdresse().getAddressID())) {
                    AddressDTO address = 
                            addressReadDB.getAddressByID(customer.getAdresse().getAddressID());
                    addressWriteDB.removeAddress(address);
                }

                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = "DELETE FROM CUSTOMER WHERE customerId = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, customer.getCustomerID());
                
                int response =
                        executePreparedStatementsUpdate(connection, Arrays.asList(statement));
                
                safeClose(connection);

                if (response == 0) {
                    throw new PersistenceException(REMOVE_FAIL);
                } else {
                    return customer.getCustomerID();
                }

            } else {
                throw new PersistenceException(UNVALID_ID
                        + "removeCustomer");
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }

    }

    private String getUniqueCustomerID() throws SQLException {

        List<CustomerDTO> customerList = customerRead.getAllCustomerList();

        Date date = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                + date.toLocaleString().substring(3, 5) + date.toLocaleString().substring(6, 10);

        if (customerList.size() > 0) {

            String id;
            boolean exist = false;

            for (int i = 1; i < 1000; i++) {

                if (i > 99) {
                    id = dateID + Integer.toString(i);
                } else if (i > 9) {
                    id = dateID
                            + "0"
                            + Integer.toString(i);
                } else {
                    id = dateID
                            + "00"
                            + Integer.toString(i);
                }

                exist = false;

                for (Iterator<CustomerDTO> iterator = customerList.iterator(); iterator
                        .hasNext();) {

                    CustomerDTO customerDTO = (CustomerDTO) iterator.next();

                    if (id != null && !id.equals("") && id.equals(customerDTO.getCustomerID())) {
                        exist = true;
                        break;
                    }

                }

                if (!exist) {
                    return id;
                }

            }

        } else {
            return dateID
                    + "001";
        }

        return null;

    }

    public boolean existCustomerID(String id) throws SQLException {

        if (id != null && !id.equals("")) {

            CustomerDTO customer = customerRead.getCustomerByID(id);

            if (customer != null) {
                return true;
            }

        } else {
            throw new PersistenceException(UNVALID_ID
                    + "existCustomerID");
        }

        return false;

    }

    public boolean checkAddressIsUsedByID(String id) throws SQLException {

        List<CustomerDTO> allCustomersList = customerRead.getAllCustomerList();

        for (Iterator<CustomerDTO> iterator = allCustomersList.iterator(); iterator.hasNext();) {

            CustomerDTO customerDTO = (CustomerDTO) iterator.next();

            if (customerDTO.getAdresse().getAddressID().equals(id)) {
                return true;
            }
        }

        return false;

    }

}
