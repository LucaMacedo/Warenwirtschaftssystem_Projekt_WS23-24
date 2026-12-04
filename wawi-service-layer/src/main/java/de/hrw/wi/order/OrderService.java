package de.hrw.wi.order;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import de.hrw.wi.business.Customer;
import de.hrw.wi.business.Order;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence_order.IOrderReadDB;
import de.hrw.wi.persistence_order.IOrderWriteDB;


public class OrderService implements IOrderService {

    private static final String DOT = ".";
    private static final String NULL = "0";
    
    private static final String COLUM = " : ";
    private static final String START = "--- Start -----------------------------";
    private static final String END = "--- End -------------------------------";
    private static final String LINE = "------------------------------------";
    private static final String LINELONG = " ---------------------------------------"
            + "-----------";
    //private static final String ERROR = "ERROR displayAllOrdersByDate -> Unvalid date";
    private static final String ORDER = "#Order ";
    
    IOrderReadDB orderRead;
    IOrderWriteDB orderWrite;
    OrderService orderService;

    public OrderService(IOrderReadDB orderRead, IOrderWriteDB orderWrite) {
        super();

        this.orderRead  = orderRead;
        this.orderWrite = orderWrite;

    }


    @Override
    public boolean addOrder(Order order) throws SQLException {

        if (order == null || order.getOrderID() == null) {
            return false;
        }
        
        System.out.println(" Add Order " + order.getOrderID() + " ... ");
        
        if (!orderWrite.addOrder(order.generateDTO()).equals("")) {
            
            System.out.println(" Add success ");
            
            return true;
            
        }

        return false;

    }

    @Override
    public boolean updateOrder(Order order) throws SQLException {

        if (order == null || order.getOrderID() == null) {
            return false;
        }

        return !orderWrite.updateOrder(order.generateDTO()).equals("");
    }

    @Override
    public boolean deleteOrder(Order order) throws SQLException {

        if (order != null) {
            if (order.getOrderID() != null && !order.getOrderID().equals("")) {
                System.out.println("Deleating Order: "
                        + order.getOrderID()
                        + " | Success: "
                        + !orderWrite.deleteOrder(order.generateDTO()).equals(""));
                return true;
            } else {
                System.out.println(
                        "Deleating Order: ERROR by deleating Order -> OrderID is undefined");
            }
        } else {
            System.out.println("Deleating Order: ERROR by deleating Order -> Order is undefined");
        }

        return false;

    }

    @Override
    public List<Order> getAllOrderByCustomerList(Customer customer) throws SQLException {
        List<Order> orderList = new ArrayList<Order>();
        List<OrderDTO> orderDTOList = orderRead.getAllOrderByCustomerList(customer.generateDTO());
        
        for (Iterator<OrderDTO> iterator = orderDTOList.iterator(); iterator.hasNext();) {
            OrderDTO orderDTO = (OrderDTO) iterator.next();
            Order order = generateOrder(orderDTO);
            orderList.add(order);
        }
        
        System.out.println("Orders by Customer "
                + customer.getCustomerID()
                + customer.getCustomerPrename()
                + customer.getCustomerLastname()
                + COLUM);
        System.out.println(START);

        for (Iterator<Order> iterator = orderList.iterator(); iterator.hasNext();) {
            Order order = iterator.next();
            System.out.println("Order"
                    + COLUM);
            order.display();
            System.out.println(LINE);
        }

        System.out.println(END);
        System.out.println("");
        
        return orderList;
        
    }

    @Override
    public List<Order> getAllOrderByProduct(Product product) throws SQLException {

        List<OrderDTO> dtoList = orderRead.getAllOrderByProductList(product.generateProductDTO());
        List<Order> list = new ArrayList<Order>();

        for (Iterator<OrderDTO> iterator = dtoList.iterator(); iterator.hasNext();) {
            OrderDTO orderDto = (OrderDTO) iterator.next();
            list.add(generateOrder(orderDto));

        }

        System.out.println(" Orders by Product -> ID: "
                + product.getProductCode()
                + COLUM);
        System.out.println(START + LINE);
        System.out.println("");

        int counter = 1;

        for (Iterator<Order> iterator = list.iterator(); iterator.hasNext();) {
            Order order = (Order) iterator.next();
            System.out.println(ORDER + counter + LINELONG);
            order.display();
            counter++;
            System.out.println(LINE + LINE);
            System.out.println("");
        }

        System.out.println(END + LINE);
        System.out.println("");


        return list;

    }

    public boolean cancelOrder(Order order, String reason) throws SQLException {
        
        order.setReason(reason);
        
        Order activeOrder = generateOrder(orderRead.getOrderByID(order.getOrderID()));

        System.out.println(" #Bef"
                + "ore -> OrderID: "
                + activeOrder.getOrderID()
                + " | Cancele"
                + "d: "
                + activeOrder.getCanceled()
                + " ----"
                + "-----------------");

        System.out.println("");

        activeOrder.display();

        orderWrite.cancelOrder(order.generateDTO());

        Order canceledOrder = generateOrder(orderRead.getOrderByID(order.getOrderID()));

        System.out.println(" #After "
                + "-> OrderID: "
                + canceledOrder.getOrderID()
                + " | Canceled: "
                + canceledOrder.getCanceled()
                + " ----------"
                + "-------------");

        System.out.println("");

        canceledOrder.display();
        
        return true;
        
    }

    @SuppressWarnings("deprecation")
    @Override
    public List<Order> getAllOrderByDate(Date date) throws SQLException {

        String day;
        String month;

        if (date.getDate() < 10) {
            day = NULL + Integer.toString(date.getDate());
        } else {
            day = Integer.toString(date.getDate());
        }

        if (date.getMonth() < 10) {
            month = NULL + Integer.toString(date.getMonth());
        } else {
            month = Integer.toString(date.getMonth());
        }

        String convertedDate = day + DOT + month + DOT + date.getYear();

        Order order = new Order(convertedDate);

        List<OrderDTO> orderDTOList = orderRead.getAllOrderByDateList(order.generateDTO());
        List<Order> orderList = new ArrayList<>();

        if (orderDTOList.size() > 0) {
            for (OrderDTO orderDTO : orderDTOList) {
                orderList.add(generateOrder(orderDTO));
            }
        }
        
        if (date != null) {

            System.out.println(" Orders by Date "
                    + convertedDate
                    + COLUM);
            System.out.println(" --- Start ---"
                    + "------------"
                    + "---------"
                    + "-----"
                    + "----------------------"
                    + "--------------");
            System.out.println("");

            int counter = 1;

            for (Iterator<Order> iterator = orderList.iterator(); iterator.hasNext();) {
                Order orderDisplay = (Order) iterator.next();
                System.out.println(ORDER + counter + LINELONG);
                orderDisplay.display();
                counter++;
                System.out.println(LINELONG + LINE);
                System.out.println("");
            }

            System.out.println(END + LINE);
            System.out.println("");

        }

        return orderList;

    }

    public Order generateOrder(OrderDTO orderDTO) {

        List<Position> positions = new ArrayList<>();

        for (PositionDTO positionDTO : orderDTO.getPositions()) {
            positions.add(generatePosition(positionDTO));
        }

        Order order = new Order(orderDTO.getOrderID(), orderDTO.getCustomerID(), orderDTO.getDate(),
                orderDTO.getTimeStamp(), orderDTO.getValueEuro(), orderDTO.getValueCent(),
                positions);

        order.setCanceled(orderDTO.getCanceled());
        order.setReason(order.getReason());
        order.setDelivered(orderDTO.getDelivered());

        return order;

    }

    public Position generatePosition(PositionDTO positionDTO) {

        return new Position(positionDTO.getPositionID(), positionDTO.getOrderID(),
                generateProduct(positionDTO.getProduct()), positionDTO.getAmount(),
                positionDTO.getCanceled());

    }

    public Product generateProduct(ProductDTO productDTO) {

        return new Product(productDTO.getDescription(), productDTO.getProductID(),
                productDTO.getSize(), productDTO.getPriceEuro(), productDTO.getPriceCent());

    }

    @Override
    public boolean deliveredOrder(Order order) throws SQLException {
        
        Order activeOrder = generateOrder(orderRead.getOrderByID(order.getOrderID()));

        System.out.println(" #Before -> OrderID: "
                + activeOrder.getOrderID()
                + " | Delivered: "
                + activeOrder.getDelivered()
                + " ---------------------");

        System.out.println("");

        activeOrder.display();

        orderWrite.deliverOrder(order.generateDTO());

        Order canceledOrder = generateOrder(orderRead.getOrderByID(order.getOrderID()));

        System.out.println(" #After -> OrderID: "
                + canceledOrder.getOrderID()
                + " | Delivered:"
                + " "
                + canceledOrder.getDelivered()
                + " -----------------------");

        System.out.println("");

        canceledOrder.display();
        
        return true;
        
    }

    @Override
    public List<Order> customerHistory(Customer customer) throws SQLException {

        List<OrderDTO> list = orderRead.getAllOrderByCustomerList(customer.generateDTO());
        List<Order> orderList = new ArrayList<Order>();

        for (Iterator<OrderDTO> iterator = list.iterator(); iterator.hasNext();) {
            OrderDTO orderDTO = (OrderDTO) iterator.next();
            orderList.add(generateOrder(orderDTO));
        }

        return orderList;

    }


    @Override
    public List<Order> canceledOrders() throws SQLException {
        
        List<OrderDTO> dtoList      = orderRead.getAllCanceledOrderList();
        List<Order>    orderList    = new ArrayList<Order>();
        
        for (Iterator<OrderDTO> iterator = dtoList.iterator(); iterator.hasNext();) {
            OrderDTO orderDTO = (OrderDTO) iterator.next();
            orderList.add(generateOrder(orderDTO));
        }
        
        System.out.println(" Canceled Orders : ");
        System.out.println("");
        
        for (Iterator<Order> iterator = orderList.iterator(); iterator.hasNext();) {
            Order order = (Order) iterator.next();
            order.display();
        }
        
        return orderList;
        
    }

    /*
    @Override
    public boolean displayCustomerHistory(Customer customer) throws SQLException {

        List<Order> list = customerHistory(customer);

        System.out.println(" Customer History for "
                + customer.getCustomerID());
        System.out.println("");

        for (Iterator<Order> iterator = list.iterator(); iterator.hasNext();) {
            Order order = (Order) iterator.next();
            order.display();
        }

        return true;

    }
    */

}
