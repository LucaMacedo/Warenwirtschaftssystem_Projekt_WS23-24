package de.hrw.wi.persistence_customer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.ContactDTO;
import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.RealDatabase;
import de.hrw.wi.persistence_address.AddressReadDB;
import de.hrw.wi.persistence_address.IAddressReadDB;

public class CustomerReadDB extends RealDatabase implements ICustomerReadDB {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    //private static final String NO_DATA = "No Data by the Query:";
    private static final String UNVALID_ID = "Operation Failed Unvalid ID by function: ";

    IAddressReadDB addressReadDB;
    
    public CustomerReadDB() {
        addressReadDB = new AddressReadDB();
    }
    
    @Override
    public CustomerDTO getCustomerByID(String id) throws SQLException {

        if (id != null && !id.equals("")) {
            
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement("SELECT * FROM CUSTOMER WHERE customerId = ?");
            statement.setString(1, id);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function getCustomerByID");
                */
                System.out.print("");
            } else { 
                AddressDTO address;
                while (result.next()) {
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          );
                }
            }
        }

        return null;

    }

    @Override
    public CustomerDTO getCustomerByPrename(String prename) throws SQLException {

        if (prename != null && !prename.equals("")) {
            
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement("SELECT * FROM CUSTOMER WHERE prename = ?");
            statement.setString(1, prename);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function getCustomerByPrename");
                */
                System.out.print("");
            } else {
                AddressDTO address;
                while (result.next()) {
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          );  
                }
            }
        }

        return null;

    }

    @Override
    public CustomerDTO getCustomerByLastname(String lastname) throws SQLException {

        if (lastname != null && !lastname.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement("SELECT * FROM CUSTOMER WHERE lastname = ?");
            statement.setString(1, lastname);
            ResultSet result = statement.executeQuery();
            
            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function getCustomerByLastname");
                */
                System.out.print("");
            } else {
                AddressDTO address;
                while (result.next()) {
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          ); 
                }
            }
        }

        return null;

    }

    @Override
    public CustomerDTO getCustomerByFullname(String prename, String lastname) throws SQLException {

        if (prename != null && !prename.equals("") && lastname != null && !lastname.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection
                    .prepareStatement("SELECT * FROM CUSTOMER WHERE prename = ? AND lastname = ?");
            statement.setString(1, prename);
            statement.setString(2, lastname);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function getCustomerByFullname");
                */
                System.out.print("");
            } else {
                AddressDTO address;
                while (result.next()) {
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          ); 
                }
            }
        }

        return null;

    }

    @Override
    public CustomerDTO getCustomerByBirthday(String birthday) throws SQLException {

        if (birthday != null && !birthday.equals("")) {
            
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement("SELECT * FROM CUSTOMER WHERE birthdate = ?");
            statement.setString(1, birthday);
            ResultSet result = statement.executeQuery();
            
            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function getCustomerByBirthday");
                */
                System.out.print("");
            } else {
                AddressDTO address = null;
                while (result.next()) {
                    
                    if (result.getString(6) != null
                        && result.getString(6).equals("")
                        && result.getString(6).length() > 0
                    ) {
                        address = addressReadDB.getAddressByID(result.getString(6));
                    }
                    
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          ); 
                }
            }
        }
        return null;
    }

    @Override
    public CustomerDTO getCustomerByPrenameAndBirthday(String prename, String birthday)
            throws SQLException {

        if (prename != null && !prename.equals("") && birthday != null && !birthday.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection
                    .prepareStatement("SELECT * FROM CUSTOMER WHERE prename = ? AND birthdate = ?");
            statement.setString(1, prename);
            statement.setString(2, birthday);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by "
                        + "function getCustomerByPrenameAndBirthday");
                */
                System.out.print("");
            } else {
                AddressDTO address;
                while (result.next()) {
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          ); 
                }
            }
        }

        return null;

    }

    @Override
    public CustomerDTO getCustomerByLastnameAndBirthday(String lastname, String birthday)
            throws SQLException {

        if (lastname != null && !lastname.equals("") && birthday != null && !birthday.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(
                    "SELECT * FROM CUSTOMER WHERE lastname = ? AND birthdate = ?");
            statement.setString(1, lastname);
            statement.setString(2, birthday);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + "by function"
                        + " getCustomerByLastnameAndBirthday");
                */
                System.out.print("");
            } else {
                AddressDTO address;
                while (result.next()) {
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          ); 
                }
            }
        }

        return null;

    }

    @Override
    public CustomerDTO getCustomerByFullnameAndBirthday(String prename, String lastname,
            String birthday) throws SQLException {

        if (prename != null && !prename.equals("") && lastname != null && !lastname.equals("")
                && birthday != null && !birthday.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement("SELECT * FROM CUSTOMER WHERE "
                            + "prename = ? AND lastname = ? AND birthdate = ?");
            statement.setString(1, prename);
            statement.setString(2, lastname);
            statement.setString(3, birthday);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + ""
                        + "by function getCustomerByFullnameAndBirthday");
                */
                System.out.print("");
            } else {
                AddressDTO address;
                while (result.next()) {
                    
                    address = addressReadDB.getAddressByID(result.getString(6));
                    if (address == null) {
                        address = new AddressDTO("", "", "", "", "", "", "");
                    }
                    return new CustomerDTO(result.getString(1),
                                           result.getString(2),
                                           result.getString(3),
                                           result.getString(4),
                                           result.getString(5),
                                           address,
                                           new ContactDTO(result.getString(7),
                                                          result.getString(8))
                                          ); 
                }
            }
        }

        return null;

    }

    @Override
    public List<CustomerDTO> getAllCustomerList() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM CUSTOMER");
        ResultSet result = statement.executeQuery();
        List<CustomerDTO> customerList = new ArrayList<CustomerDTO>();

        if (!result.isBeforeFirst()) {
            /*
            System.out.println(NO_DATA
                    + statement.toString()
                    + " "
                    + "by function getAllCustomerList");
            */
            return customerList;
        } else {
            AddressDTO address;
            while (result.next()) {     
                address = addressReadDB.getAddressByID(result.getString(6));
                if (address == null) {
                    address = new AddressDTO("", "", "", "", "", "", "");
                }
                customerList.add(new CustomerDTO(result.getString(1),
                                                 result.getString(2),
                                                 result.getString(3),
                                                 result.getString(4),
                                                 result.getString(5),
                                                 address,
                                                 new ContactDTO(result.getString(7),
                                                                result.getString(8))
                                                )); 
            }

            return customerList;

        }

    }

    @Override
    public Set<CustomerDTO> getAllCustomerSet() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement("SELECT * FROM "
                + "CUSTOMER");
        ResultSet result = statement.executeQuery();
        Set<CustomerDTO> customerSet = new HashSet<CustomerDTO>();

        if (!result.isBeforeFirst()) {
            /*
            System.out.println(NO_DATA
                    + statement.toString()
                    + " by function "
                    + "getAllCustomerList");
            */
            return customerSet;
        } else {
            AddressDTO address;
            while (result.next()) {
                address = addressReadDB.getAddressByID(result.getString(6));
                if (address == null) {
                    address = new AddressDTO("", "", "", "", "", "", "");
                }
                customerSet.add(new CustomerDTO(result.getString(1),
                                                result.getString(2),
                                                result.getString(3),
                                                result.getString(4),
                                                result.getString(5),
                                                address,
                                                new ContactDTO(result.getString(7),
                                                               result.getString(8))
                                               )); 
            }

            return customerSet;

        }

    }

    @Override
    public boolean existCustomerByID(String id) throws SQLException {

        if (id != null && !id.equals("")) {

            CustomerDTO customer = getCustomerByID(id);

            if (customer != null) {
                return true;
            }

        } else {
            throw new PersistenceException(UNVALID_ID
                    + "existCustomerID");
        }

        return false;

    }

}
