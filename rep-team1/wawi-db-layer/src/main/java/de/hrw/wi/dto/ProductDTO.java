
package de.hrw.wi.dto;

public class ProductDTO {

    private String productID;
    private String description;
    private int priceEuro;
    private int priceCent;
    private int size;

    public ProductDTO(String productID, String description, int priceEuro, int priceCent) {
        super();
        this.productID = productID;
        this.description = description;
        this.priceEuro = priceEuro;
        this.priceCent = priceCent;
    }

    public ProductDTO(String productID, String description, int priceEuro, int priceCent,
            int size) {
        super();
        this.productID = productID;
        this.description = description;
        this.priceEuro = priceEuro;
        this.priceCent = priceCent;
        this.size = size;
    }

    public String getProductID() {
        return productID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPriceEuro() {
        return priceEuro;
    }

    public void setPriceEuro(int priceEuro) {
        this.priceEuro = priceEuro;
    }

    public int getPriceCent() {
        return priceCent;
    }

    public void setPriceCent(int priceCent) {
        this.priceCent = priceCent;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

}
