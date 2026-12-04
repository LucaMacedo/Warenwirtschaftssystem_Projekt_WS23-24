package de.hrw.wi.presentation;

import java.sql.Date;
import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Address;
import de.hrw.wi.business.Contact;
import de.hrw.wi.business.Customer;
import de.hrw.wi.business.Order;
import de.hrw.wi.business.Product;
import de.hrw.wi.customer.CustomerService;
import de.hrw.wi.customer.ICustomerService;
import de.hrw.wi.databaseSetup.InitialDatabaseSetup;
import de.hrw.wi.order.IOrderService;
import de.hrw.wi.order.OrderService;
import de.hrw.wi.persistence_customer.CustomerReadDB;
import de.hrw.wi.persistence_customer.CustomerWriteDB;
import de.hrw.wi.persistence_order.OrderReadDB;
import de.hrw.wi.persistence_order.OrderWriteDB;

class MainPresentation {

    private static final String ID = "19052023001";
    
    static IOrderService    orderService;
    static ICustomerService customerService;
    
    @BeforeAll
    static void main() throws Exception {
        InitialDatabaseSetup.main(null);
        orderService    = new OrderService(new OrderReadDB(), new OrderWriteDB());
        customerService = new CustomerService(new CustomerReadDB(), new CustomerWriteDB());
    }
    
    @SuppressWarnings("deprecation")
    @Test
    void mainPresentation() throws SQLException {
        
        
        System.out.println("");
        System.out.println(" ### MAIN PRESENTATION ### ");
        System.out.println("");
        System.out.println(" Preeentation: all Orders by date");
        System.out.println("");
        
        orderService.getAllOrderByDate(new Date(2023, 05, 10));
        
        System.out.println("");
        System.out.println(" Preeentation: cancel a Order");
        System.out.println("");
        
        orderService.cancelOrder(new Order("19052023001001", ID), 
                "Falscher Preis");
        
        System.out.println("");
        System.out.println(" Preeentation: delivered a Order");
        System.out.println("");
        
        orderService.deliveredOrder(new Order("19052023001002", "19052023002"));
        
        System.out.println("");
        System.out.println(" Preeentation: all Orders by Product");
        System.out.println("");
        
        orderService.getAllOrderByProduct(
                new Product("", "0885909560462", 0, 0, 0));
        
        System.out.println("");
        System.out.println(" Preeentation: CustommerHistory");
        System.out.println("");
        
        orderService.getAllOrderByCustomerList(new Customer(
                ID, "", "", "", "", 
                new Address("", "", "", "", "", "", ""), new Contact("", "")));
        
        System.out.println("");
        System.out.println(" Preeentation: Canceled Orders");
        System.out.println("");
        
        orderService.canceledOrders();
        
        /*
        System.out.println("");
        System.out.println(" Preeentation: Best Customer");
        System.out.println("");
        
        customerService.getBestCustomerMap();
        */ 
        
    }

}
