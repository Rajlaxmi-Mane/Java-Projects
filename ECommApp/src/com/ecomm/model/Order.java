package com.ecomm.model;

public class Order {
    private int orderId;
    private String address;
    private long contact;
    private Product product;

    public Order(String address, long contact, Product product) {
        this. orderId = hashCode();
        this.address = address;
        this.contact = contact;
        this.product = product;
    }
}