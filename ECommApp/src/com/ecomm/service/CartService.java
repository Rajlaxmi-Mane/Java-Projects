package com.ecomm.service;

import java.util.LinkedHashMap;
import java.util.Map;
import com.ecomm.model.Product;
import com.ecomm.model.Cart;
import com.ecomm.service.ProductService.*;

public class CartService {
    private Map<Integer, Product> cart = new LinkedHashMap();
    ProductService productService ;

    public CartService(ProductService productService){
        this.productService = productService;
    }

    // Display all cart items
    public void displayCart(){
        for(Map.Entry<Integer, Product> items : cart.entrySet()){
            if(items.getValue().getQuantity() == 0){
                System.out.println("Not Available - " + items);
            }else
                System.out.println(items);
        }
    }


    // Add product to cart
    public void addToCart(int productId) {
        Product product = productService.searchProduct(productId);
        cart.put(productId, product);
        System.out.println("Product added to cart");
    }

    // remove from cart
    public void removeFromCart(int productId) {
        Product product = productService.searchProduct(productId);
        cart.remove(product.getProductId());
        System.out.println("Product removed from cart");
    }

    //Search in cart
    public Product searchProductInCart(int productId) {
        if(productId <= 0){
            System.out.println("Invalid Product ID");
            return null;
        }

        return cart.get(productId);
    }

}