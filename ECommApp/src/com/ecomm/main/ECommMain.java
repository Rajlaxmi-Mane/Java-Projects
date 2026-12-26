package com.ecomm.main;

import com.ecomm.service.CartService;
import com.ecomm.service.ProductService;
import com.ecomm.model.Product;
import com.ecomm.service.OrderService;

import java.util.Scanner;

public class ECommMain {

    private static Scanner sc = new Scanner(System.in);
    private static ProductService service = new ProductService();
    private static CartService cartService = new CartService(service);
    private static OrderService orderService = new OrderService(cartService, service);

    public static void main(String[] args) {
        byte choice = 0;

        do{
            System.out.println("1 - Add product");
            System.out.println("2 - Remove product");
            System.out.println("3 - Search product");
            System.out.println("4 - Display all products");
            System.out.println("5 - Update product");
            System.out.println("6 - Add product to cart");
            System.out.println("7 - View cart");
            System.out.println("8 - View orders");
            System.out.println("9 - Return");
            System.out.println("Enter your choice");
            choice = sc.nextByte();

            switch(choice) {
                case 1 : {
                    System.out.println("Enter product ID:");
                    int productId = sc.nextInt();
                    System.out.println("Enter product name:");
                    String productName = sc.next();
                    System.out.println("Enter product price:");
                    double price = sc.nextDouble();
                    System.out.println("Enter product Quantity:");
                    int quantity = sc.nextInt();
                    service.addProduct(new Product(productId, productName, price, quantity));
                    break;
                }
                case 2 : {
                    System.out.println("Enter product ID:");
                    int productId = sc.nextInt();
                    service.deleteProduct(productId);
                    break;
                }
                case 3 : {
                    System.out.println("Enter product ID:");
                    int productId = sc.nextInt();
                    System.out.println(service.searchProduct(productId));
                    break;
                }
                case 4 : {
                    service.getAllProducts();
                    break;
                }
                case 5 : {
                    System.out.println("Enter product ID:");
                    int productId = sc.nextInt();
                    System.out.println("Enter product Quantity:");
                    int quantity = sc.nextInt();
                    service.updateProduct(productId, quantity);
                    break;
                }
                case 6 : {
                    System.out.println("Enter product ID:");
                    int productId = sc.nextInt();
                    cartService.addToCart(productId);
                    break;
                }
                case 7 : {
                    goToCart();
                    break;
                }
                case 8 : {
                    goToOrders();
                    break;
                }
                case 9 : {
                    System.out.println("Thank You!!!");
                    break;
                }
                default : {
                    System.out.println("Wrong Choice!!!");
                }
            }
        }while(choice != 9);
    }
    public static void goToCart(){
        byte choice;
        do{
            cartService.displayCart();
            System.out.println("1-Remove product from cart");
            System.out.println("2-Search product");
            System.out.println("3-Purchase product");
            System.out.println("4-Go to product list");
            System.out.println("Enter Your choice");
            choice = sc.nextByte();

            switch(choice){
                case 1 : {
                    System.out.println("Enter product ID");
                    int productId = sc.nextInt();
                    cartService.removeFromCart(productId);
                    break;
                }
                case 2 : {
                    System.out.println("Enter product ID");
                    int productId = sc.nextInt();
                    System.out.println(cartService.searchProductInCart(productId));
                    break;
                }
                case 3 : {
                    placeOrder();
                    break;
                }
                case 4 : {
                    return;
                }

                default : {
                    System.out.println("Wrong choice");
                    break;
                }
            }
        }while(choice != 4);
    }

    public static void goToOrders(){

        int choice;
        do{
            orderService.viewOrders();
            System.out.println("1-Cancel Order");
            System.out.println("2-Return to product list");
            System.out.println("Enter your choice");
            choice = sc.nextInt();

            switch(choice) {
                case 1: {
                    System.out.println("Enter product id");
                    int productId = sc.nextInt();
                    orderService.cancelOrder(productId);
                    break;
                }
                case 2: {
                    return;
                }
                default : {
                    System.out.println("Wrong choice");
                    break;
                }
            }

        }while(choice != 3);
    }

    public static void placeOrder(){
        System.out.println("Enter product ID ");
        int productId = sc.nextInt();
        Product product = cartService.searchProductInCart(productId);

        if(product.getQuantity() == 0){
            System.out.println("Product Not Available!!");
            return;
        }

        if(product == null){
            System.out.println("First add product to cart");
            return;
        }

        System.out.println("Enter Address ");
        String address = sc.next();
        System.out.println("Enter Contact ");
        long contact = sc.nextLong();
        orderService.placeOrder(productId, address, contact, product);
    }
}