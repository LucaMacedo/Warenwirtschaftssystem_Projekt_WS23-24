package de.hrw.wi.customer;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.HashMap;

import de.hrw.wi.business.Address;
import de.hrw.wi.business.Contact;
import de.hrw.wi.business.Customer;
import de.hrw.wi.business.Order;
import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.order.IOrderService;

import de.hrw.wi.persistence_customer.ICustomerReadDB;
import de.hrw.wi.persistence_customer.ICustomerWriteDB;

public class CustomerService implements ICustomerService {

    ICustomerReadDB customerRead;
    ICustomerWriteDB customerWrite;
    IOrderService orderService;

    public CustomerService(ICustomerReadDB customerRead, ICustomerWriteDB customerWrite) {
        super();
        this.customerRead = customerRead;
        this.customerWrite = customerWrite;
    }

    public CustomerService(ICustomerReadDB customerRead, ICustomerWriteDB customerWrite,
            IOrderService orderService) {
        super();
        this.customerRead = customerRead;
        this.customerWrite = customerWrite;
        this.orderService = orderService;
    }

    @Override
    public boolean addCustomer(Customer customer) throws SQLException {
        if (customer == null || customer.getCustomerPrename() == null
                || customer.getCustomerLastname() == null) {
            return false;
        }

        return !customerWrite.addCustomer(customer.generateDTO()).equals("");
    }

    @Override
    public boolean updateCustomer(Customer customer) throws SQLException {
        if (customer == null || customer.getCustomerPrename() == null
                || customer.getCustomerLastname() == null) {
            return false;
        }
        return !customerWrite.updateCustomer(customer.generateDTO()).equals("");
    }

    @Override
    public boolean deleteCustomer(Customer customer) throws SQLException {
        if (customer == null || customer.getCustomerPrename() == null
                || customer.getCustomerLastname() == null) {
            return false;
        }
        return !customerWrite.removeCustomer(customer.generateDTO()).equals("");
    }

    @Override
    public Customer getCustomerByID(String id) throws SQLException {
        return generateCustomer(customerRead.getCustomerByID(id));
    }

    @Override
    public Customer getCustomerByPrename(String prename) throws SQLException {
        return generateCustomer(customerRead.getCustomerByPrename(prename));
    }

    @Override
    public Customer getCustomerByLastname(String lastname) throws SQLException {
        return generateCustomer(customerRead.getCustomerByLastname(lastname));
    }

    @Override
    public Customer getCustomerByFullname(String prename, String lastname) throws SQLException {
        return generateCustomer(customerRead.getCustomerByFullname(prename, lastname));
    }

    @Override
    public Customer getCustomerByBirthday(String birthday) throws SQLException {
        return generateCustomer(customerRead.getCustomerByBirthday(birthday));
    }

    @Override
    public Customer getCustomerByPrenameAndBirthday(String prename, String birthday)
            throws SQLException {
        return generateCustomer(customerRead.getCustomerByPrenameAndBirthday(prename, birthday));
    }

    @Override
    public Customer getCustomerByLastnameAndBirthday(String lastname, String birthday)
            throws SQLException {
        return generateCustomer(customerRead.getCustomerByLastnameAndBirthday(lastname, birthday));
    }

    @Override
    public Customer getCustomerByFullnameAndBirthday(String prename, String lastname,
            String birthday) throws SQLException {
        return generateCustomer(
                customerRead.getCustomerByFullnameAndBirthday(prename, lastname, birthday));
    }

    @Override
    public List<Customer> getAllCustomerList() throws SQLException {

        List<Customer> customerList = new ArrayList<Customer>();
        List<CustomerDTO> customerDTOList = customerRead.getAllCustomerList();

        for (Iterator<CustomerDTO> iterator = customerDTOList.iterator(); iterator.hasNext();) {

            CustomerDTO customerDTO = (CustomerDTO) iterator.next();
            customerList.add(generateCustomer(customerDTO));

        }

        return customerList;
    }

    @Override
    public Set<Customer> getAllCustomerSet() throws SQLException {

        Set<Customer> customerSet = new HashSet<Customer>();
        Set<CustomerDTO> customerDTOSet = customerRead.getAllCustomerSet();

        for (Iterator<CustomerDTO> iterator = customerDTOSet.iterator(); iterator.hasNext();) {

            CustomerDTO customerDTO = (CustomerDTO) iterator.next();
            customerSet.add(generateCustomer(customerDTO));

        }

        return customerSet;
    }

    @Override
    public boolean existCustomerByID(String id) throws SQLException {
        return customerRead.existCustomerByID(id);
    }

    private Customer generateCustomer(CustomerDTO customer) {
        return new Customer(customer.getCustomerID(), customer.getCustomerPrename(),
                customer.getCustomerLastname(), customer.getGender(),
                customer.getCustomerBirthday(),
                new Address(customer.getAdresse().getAddressID(), customer.getAdresse().getStreet(),
                        customer.getAdresse().getStreetnumber(),
                        customer.getAdresse().getPostalCode(), customer.getAdresse().getCity(),
                        customer.getAdresse().getCountry(), customer.getAdresse().getAffix()),
                new Contact(customer.getContact().getCustomerEMail(),
                        customer.getContact().getCustomerPhone()));
    }

    class MyComparator implements Comparator<Customer> {

        Map<Customer, Double> map;

        MyComparator(Map<Customer, Double> map) {
            this.map = map;
        }

        @Override
        public int compare(Customer o1, Customer o2) {
            return ((Double) map.get(o2)).compareTo((Double) map.get(o1));
        }

    }

    @Override
    public Map<Customer, Double> getBestCustomerMap() throws SQLException {

        // Set mit allen Kunden bilden
        Set<Customer> customerSet = new HashSet<Customer>();
        customerSet = getAllCustomerSet();

        // Set für alle Orders eines Kunden
        List<Order> allOrders;

        // Variable um den Umsatz zusammenzurechnen
        int turnoverEuro = 0;
        int turnoverCents = 0;

        // Turnover und Customer zusammen speichern + Sortierte Map
        HashMap<Customer, Double> custTurnover = new HashMap<Customer, Double>();
        // Map<Customer, Double> sortedCustTurnover;

        // Falls übergebenes Set leer ist
        if (customerSet == null || customerSet.size() == 0) {
            System.out.println("Kein Kunde vorhanden");
            return null;
        }
        // Print Ausgabe:
        System.out.println("-----------------------");
        System.out.println("Beste Kunden:");

        // 1. Schleife die durch alle Customer durchgeht
        for (Iterator<Customer> iterator = customerSet.iterator(); iterator.hasNext();) {
            Customer customer = (Customer) iterator.next();

            allOrders = new ArrayList<Order>();
            allOrders = orderService.getAllOrderByCustomerList(customer);

            if (allOrders == null || allOrders.size() <= 0) {
                continue;
            }

            // 2.Schleife: Liste mit den Orders wird durchgegangen und
            // der Umsatz jeder einzelnen Bestellung wir aufsummiert
            for (int x = 0; x < allOrders.size(); x++) {
                turnoverEuro = turnoverEuro + allOrders.get(x).getValueEuro();
                turnoverCents = turnoverCents + allOrders.get(x).getValueCent();

                // Wenn die Cents größer als 1 Euro werden dann wird das auf die Euros gerechnet
                if (turnoverCents >= 100) {
                    turnoverCents = turnoverCents - 100;
                    turnoverEuro = turnoverEuro + 1;
                }
            }

            // Umwandlung von 2 int Werten in 1 double Wert
            double dturnoverEuro = turnoverEuro;
            double dturnoverCents = turnoverCents;
            dturnoverCents = dturnoverCents / 100;
            double turnoverTotal = dturnoverCents + dturnoverEuro;

            // Speichern von der CustID + TurnoverTotal in Map
            custTurnover.put(customer, turnoverTotal);

            // Print Ausgabe:
            System.out.println("Kunde: "
                    + customer.getCustomerLastname()
                    + " "
                    + customer.getCustomerPrename());
            System.out.println("Umsatz: "
                    + turnoverTotal + " Euro");

            // Variablen wieder nullen
            turnoverCents = 0;
            turnoverEuro = 0;
            dturnoverCents = 0;
            dturnoverEuro = 0;
            turnoverTotal = 0;
        }

        // Customer Map sortieren
        MyComparator comp = new MyComparator(custTurnover);
        Map<Customer, Double> sortedCustTurnover = new TreeMap<Customer, Double>(comp);
        sortedCustTurnover.putAll(custTurnover);
        return sortedCustTurnover;
    }

}
