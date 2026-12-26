package com.ecomm.service;

import java.util.Map;
import java.util.LinkedHashMap;
import com.ecomm.model.Order;
import com.ecomm.model.Product;
import com.ecomm.service.ProductService;

public class OrderService {

    CartService cartService ;
    ProductService productService;
    Map<Integer, Order> orders = new LinkedHashMap();

    public OrderService(CartService cartService, ProductService productService){
        this.cartService = cartService;
        this.productService = productService;
    }

    //Place order
    public void placeOrder(int productId, String address, long contact, Product product){
        if(product.getQuantity() == 0){
            System.out.println("Product is out of stock");
            return;
        }

        orders.put(productId,new Order(address, contact, product));
        product.setQuantity(product.getQuantity() - 1);
        System.out.println("Order Placed!!!");
    }

    // View orders
    public void viewOrders(){
        if(orders.isEmpty()){
            System.out.println("No order placed");
            return;
        }

        for(Map.Entry<Integer, Order> order : orders.entrySet()){
            System.out.println(order);
        }
    }

    public void cancelOrder(int productId){
        Product product = productService.searchProduct(productId);
        if(orders.get(productId) == null){
            System.out.println("Product is not in order list");
            return;
        }

        orders.remove(productId);
        product.setQuantity(product.getQuantity()+1);
        System.out.println("Order Cancelled");
    }
}
