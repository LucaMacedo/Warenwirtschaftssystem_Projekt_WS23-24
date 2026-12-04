package de.hrw.wi.dto;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OrderDTO {

    String orderID;
    String customerID;
    String date;
    String timeStamp;
    int valueEuro;
    int valueCent;
    List<PositionDTO> positions;
    String canceled;
    String reason;
    String delivered;

    public OrderDTO(String orderID) {
        super();
        this.orderID = orderID;
    }

    String no = "false";

    public OrderDTO(String orderID, String customerID, String date, String timeStamp, int valueEuro,
            int valueCent, List<PositionDTO> positions) {
        super();
        this.orderID = orderID;
        this.customerID = customerID;
        this.date = date;
        this.timeStamp = timeStamp;
        this.valueEuro = valueEuro;
        this.valueEuro = valueCent;
        this.positions = positions;
        this.canceled  = no;
        this.reason    = "-";
        this.delivered = no;
    }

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

    public List<PositionDTO> getPositions() {
        return positions;
    }

    public void setPositions(List<PositionDTO> positions) {
        this.positions = (ArrayList<PositionDTO>) positions;
    }

    public int getValueEuro() {
        
        int summEuro = 0;
        int summCent = 0;
        
        if (positions != null && positions.size() > 0) {
        
            for (Iterator<PositionDTO> iterator = positions.iterator(); iterator.hasNext();) {
                PositionDTO positionDTO = (PositionDTO) iterator.next();
                summEuro = summEuro + (positionDTO.getProduct().getPriceEuro()
                        * positionDTO.getAmount());
            }
            
            for (Iterator<PositionDTO> iterator = positions.iterator(); iterator.hasNext();) {
                PositionDTO positionDTO = (PositionDTO) iterator.next();
                summCent = summCent + (positionDTO.getProduct().getPriceCent() 
                        * positionDTO.getAmount());
            }
            
            while (summCent >= 100) {
                summEuro++;
                summCent -= 100;
            }
        
        }
        
        return summEuro;
        
    }

    public int getValueCent() {
        
        int summCent = 0;
        
        if (positions != null && positions.size() > 0) {
        
            for (Iterator<PositionDTO> iterator = positions.iterator(); iterator.hasNext();) {
                PositionDTO positionDTO = (PositionDTO) iterator.next();
                summCent = summCent + (
                        positionDTO.getProduct().getPriceCent() * positionDTO.getAmount());
            }
            
            while (summCent >= 100) {
                summCent = summCent - 100;
            }
        
        }
        
        return summCent;
        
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setDelivered(String delivered) {
        this.delivered = delivered;
    }

}
