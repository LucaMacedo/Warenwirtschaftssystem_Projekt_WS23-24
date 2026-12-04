package de.hrw.wi.business;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//import de.hrw.wi.dto.AddressDTO;
//import de.hrw.wi.dto.ContactDTO;
//import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;

public class Order {
    
    private String orderID;
    private String customerID;
    private String date;
    private String timeStamp;
    private int valueEuro;
    private int valueCent;
    private List<Position> positions;
    private String canceled;
    private String reason;
    private String delivered;
    
    private static final String FALSE = "false";
    
    public Order() {
        
        super();
        
        this.orderID    = "";
        this.customerID = "";
        this.date       = "";
        this.timeStamp  = "";
        this.positions  = new ArrayList<Position>();
        this.canceled   = FALSE;
        this.reason     = "";
        this.delivered  = FALSE;
        
    }
    
    public Order(String orderID, String customerID) {
        
        super();
        
        if (orderID != null) {
            this.orderID = orderID;
        } else {
            this.orderID = "";
        }
        
        if (customerID != null) {
            this.customerID = customerID;
        } else {
            this.customerID = "";
        }
        
        this.date       = "";
        this.timeStamp  = "";
        this.valueEuro  = 0;
        this.valueCent  = 0;
        this.positions  = new ArrayList<Position>();  
        this.canceled   = FALSE;
        this.reason     = "";
        this.delivered  = FALSE;
        
    }

    public Order(String orderID, String customerID, String date, String timeStamp, int valueEuro,
            int valueCent, List<Position> positions) {
        
        super();
        
        if (orderID != null) {
            this.orderID = orderID;
        } else {
            this.orderID = "";
        }
        
        if (customerID != null) {
            this.customerID = customerID;
        } else {
            this.customerID = "";
        }
        
        if (date != null) {
            this.date = date;
        } else {
            this.date = "";
        }
        
        if (timeStamp != null) {
            this.timeStamp = timeStamp;
        } else {
            this.timeStamp = "";
        }
        
        this.valueEuro = valueEuro;
        this.valueCent = valueCent;
        
        if (positions != null) {
            this.positions = positions;
        } else {
            this.positions = new ArrayList<Position>();
        }
        
        this.reason    = "";
        this.canceled  = FALSE;
        this.delivered = FALSE;
        
    }
    
    public Order(String date) {
        
        super();
        
        this.orderID    = "";
        this.customerID = "";

        if (date != null) {
            this.date = date;
        } else {
            this.date = "";
        }
        
        this.timeStamp = "";
        this.valueEuro = 0;
        this.valueCent = 0;
        this.positions = new ArrayList<Position>();
        this.canceled  = FALSE;
        this.reason    = "";
        this.delivered = FALSE;
        
    }

    // Getter and Setter
    
    public String getOrderID() {
        return orderID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public int getValueEuro() {
        return valueEuro;
    }

    public void setValueEuro(int valueEuro) {
        this.valueEuro = valueEuro;
    }

    public int getValueCent() {
        return valueCent;
    }

    public void setValueCent(int valueCent) {
        this.valueCent = valueCent;
    }

    public List<Position> getPositions() {
        return positions;
    }

    public void setPositions(List<Position> positions) {
        this.positions = positions;
    }

    public String getCanceled() {
        return canceled;
    }

    public void setCanceled(String canceled) {
        this.canceled = canceled;
    }

    public String getDelivered() {
        return delivered;
    }

    public void setDelivered(String delivered) {
        this.delivered = delivered;
    }
    
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public OrderDTO generateDTO() {
        
        List<PositionDTO> liste = new ArrayList<PositionDTO>();
        
        if (positions != null) {
            if (positions.size() > 0) {
                for (Iterator<Position> iterator = this.positions.iterator(); iterator.hasNext();) {
                    Position position = (Position) iterator.next();
                    liste.add(position.generateDTO());
                }
            }

        }
        
        OrderDTO order = new OrderDTO(
                this.orderID,
                this.customerID,
                this.date,
                this.timeStamp,
                this.valueEuro,
                this.valueCent,
                liste);
        
        order.setDelivered(this.delivered);
        order.setReason(this.reason);
        order.setCanceled(this.canceled);
        
        return order;
                
    }
    
    public void display() {
        
        String cent;
        
        if (this.valueCent > 10) {
            cent = Integer.toString(this.valueCent);
        } else {
            cent = "0" + Integer.toString(this.valueCent);
        }
        
        System.out.println(
                " OrderID: "         + this.orderID 
                + " | CustomerID: " + this.customerID
                + "\t | Date: "       + this.date);
        
        System.out.println(
                " Ammount: " + this.valueEuro + "," + cent
                + "\t | Canceled : " + this.canceled
                + "\t\t | Delivered: " + this.delivered);
        
        if (this.canceled.equals("true")) {
            System.out.println(" Reason : Falscher Preis");
        }
        
        System.out.println(" ...Positions"
                + " ..............................................................");
        System.out.println("");
        
        for (Iterator<Position> iterator = positions.iterator(); iterator.hasNext();) {
            Position position = (Position) iterator.next();
            position.display();
            System.out.println("");
        }
        
    }
    
}
