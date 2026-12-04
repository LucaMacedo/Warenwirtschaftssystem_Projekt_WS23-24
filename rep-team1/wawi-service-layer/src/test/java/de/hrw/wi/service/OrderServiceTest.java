package de.hrw.wi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import de.hrw.wi.business.Address;
import de.hrw.wi.business.Contact;
import de.hrw.wi.business.Customer;
import de.hrw.wi.business.Order;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.ContactDTO;
import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.order.IOrderService;
import de.hrw.wi.order.OrderService;
import de.hrw.wi.persistence_order.IOrderReadDB;
import de.hrw.wi.persistence_order.IOrderWriteDB;

class OrderServiceTest {

    private IOrderReadDB orderRead;
    private IOrderWriteDB orderWrite;
    private IOrderService orderService;

    List<Position> positionList = new ArrayList<Position>();
    List<PositionDTO> positionList1 = new ArrayList<PositionDTO>();

    private static final String ORDERID = "12122012001001";
    private static final String CUSTOMERID = "12122012001";
    private static final String DATE = "01.01.1001";
    private static final String TIMESTAMP = "16:00:00";
    private static final int VALUEEURO = 1;
    private static final int VALUECENT = 8;

    private static final String PRODUCTNAME = "Motorolla";
    private static final String PRODUCTCODE = "0885909599999";
    private static final int SIZE = 3;
    private static final int PRICEEURO = 4;
    private static final int PRICECENT = 5;

    private static final String CUSTOMERPRENAME = "Jennifer";
    private static final String CUSTOMERLASTNAME = "Orchidee";
    private static final String GENDER = "diverse";
    private static final String CUSTOMERBIRTHDAY = "01.01.0001";

    private OrderDTO orderDTO =
            new OrderDTO(ORDERID, CUSTOMERID, DATE, TIMESTAMP, VALUEEURO, VALUECENT, positionList1);

    private static final AddressDTO ADRESSEDTO = new AddressDTO("08062023222", "Nirvana Straße",
            "Erster Stock 1x", "1", "Nirvana", "Bali", "89765");
    private static final ContactDTO CONTACTDTO =
            new ContactDTO("annalena@gmail.de", "017615975999");
    private CustomerDTO customerDTO = new CustomerDTO(CUSTOMERID, CUSTOMERPRENAME, CUSTOMERLASTNAME,
            GENDER, CUSTOMERBIRTHDAY, ADRESSEDTO, CONTACTDTO);

    private Order orderMock =
            new Order(ORDERID, CUSTOMERID, DATE, TIMESTAMP, VALUEEURO, VALUECENT, positionList);
    List<Order> orderMockList = new ArrayList<Order>();
    

    private static final Address ADRESSE = new Address("08062023001", "Aisteg Straße",
            "Erster Stock 1a", "26", "Kressbronn", "Germany", "88048");
    private static final Contact CONTACT = new Contact("regina@gmail.de", "017615975378");

    private Customer customerMock = new Customer(CUSTOMERID, CUSTOMERPRENAME, CUSTOMERLASTNAME,
            GENDER, CUSTOMERBIRTHDAY, ADRESSE, CONTACT);

    Product product = new Product(PRODUCTNAME, PRODUCTCODE, SIZE, PRICEEURO, PRICECENT);
    ProductDTO productDTO = new ProductDTO(PRODUCTNAME, PRODUCTCODE, SIZE, PRICEEURO, PRICECENT);



    @BeforeEach
    public void setup() throws Exception {

        orderRead = Mockito.mock(IOrderReadDB.class);
        orderWrite = Mockito.mock(IOrderWriteDB.class);
        orderService = Mockito.mock(IOrderService.class);
        orderService = Mockito.mock(OrderService.class);
        
        List<OrderDTO> orderList = new ArrayList<OrderDTO>();
        List<OrderDTO> product1 = new ArrayList<OrderDTO>();
        
        when(orderWrite.addOrder(any(OrderDTO.class))).thenReturn(ORDERID);
        when(orderWrite.updateOrder(any(OrderDTO.class))).thenReturn(ORDERID);
        when(orderWrite.deleteOrder(any(OrderDTO.class))).thenReturn(ORDERID);
        when(orderRead.getOrderByID(ORDERID)).thenReturn(orderDTO);
        when(orderRead.getAllOrderByCustomerList(customerDTO)).thenReturn(orderList);
        when(orderRead.getAllOrderByProductList(productDTO)).thenReturn(product1);
        when(orderRead.getAllOrderByDateList(orderDTO)).thenReturn(orderList);
        orderService = new OrderService(orderRead, orderWrite);
        orderService.getClass();
    }

    @Test
    void addOrderTest() throws SQLException {
        assertEquals(true, orderService.addOrder(orderMock));
        assertEquals(false, orderService.addOrder(null));
    }

    @Test
    void updateOrderTest() throws SQLException {
        assertEquals(true, orderService.updateOrder(orderMock));
        assertEquals(false, orderService.updateOrder(null));
    }

    @Test
    void deleteOrderTest() throws SQLException {
        assertEquals(true, orderService.deleteOrder(orderMock));
        assertEquals(false, orderService.deleteOrder(null));
    }

    @Test
    void getAllOrderByCustomerIDTest() throws SQLException {
        
        assertEquals(0, orderService.getAllOrderByCustomerList(customerMock).size());
        assertEquals(true, orderService.getAllOrderByCustomerList(customerMock).isEmpty());
        assertEquals(CUSTOMERID, orderMock.getCustomerID());
        
    }

    @Test
    void getAllOrderByProductTest() throws SQLException {
        
        assertEquals(0, orderService.getAllOrderByProduct(product).size());
        assertEquals(true, orderService.getAllOrderByProduct(product).isEmpty());
        assertEquals(PRODUCTCODE, product.getProductCode());
        
    }

    @Test
    public void testGetOrderByDate() throws SQLException {

        @SuppressWarnings("deprecation")
        Date date = new Date(2023, 05, 10);
        
        assertEquals(0, orderService.getAllOrderByDate(date).size());
        assertEquals(true, orderService.getAllOrderByDate(date).isEmpty());
        
    } 
}

