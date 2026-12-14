package com.learn.websocket.billing.dto;

import java.io.Serializable;

public class CartItemDto implements Serializable {
    private String productName;

    private Long price;

    private Long quantity;


    private String userName;

    private String action;


    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "CartItemDto{" +
                "productName='" + productName + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", userName='" + userName + '\'' +
                '}';
    }


    public void setAction(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }
}
