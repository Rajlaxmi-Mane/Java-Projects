package com.ecomm.service;

import com.ecomm.exception.ProductNotFoundException;
import com.ecomm.model.Product;
import java.util.HashMap;
import java.util.Map;


public class ProductService {

    private Map<Integer, Product> products = new HashMap();

    // Add Product
    public void addProduct(Product product){
        if(product == null){
            System.out.println("Product cannot be null");
            return;
        }
        if(products.containsKey(product.getProductId())){
            System.out.println("Product already exist");
            return;
        }

        products.put(product.getProductId(), product);

        System.out.println("Product added successfully!!!");
    }

    // Display all products
    public void getAllProducts(){
        if(products.isEmpty()){
            System.out.println("Products not available");
            return;
        }

        for(Map.Entry<Integer, Product> entry : products.entrySet()){
            if(entry.getValue().getQuantity() == 0){
                System.out.println("Not Available - " + entry.getValue());
            }else
                System.out.println(entry.getValue());
        }
    }

    // Search product
    public Product searchProduct(int productId){
        if (products.get(productId) == null){
            throw new ProductNotFoundException();
        }
        return products.get(productId);
    }

    //Delete product
    public void deleteProduct(int productId) {
        if(productId <= 0){
            System.out.println("Invalid product Id");
            return;
        }

        if(products.containsKey(productId)) {
            products.remove(productId);
            System.out.println("Product deleted");
        } else {
            System.out.println("Product not found");
        }
    }

    // Update product
    public void updateProduct(int productId, int quantity){
        Product product = products.get(productId);

        if (product != null) {
            product.setQuantity(quantity);
            System.out.println("Product updated");
        } else {
            System.out.println("Product not found");
        }
    }
}