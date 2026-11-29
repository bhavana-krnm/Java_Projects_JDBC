package OnlineShoppingManagement;

import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Customer ID : ");
        int customerId=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name : ");
        String customerName=sc.nextLine();

        Customer customer=
                new Customer(customerId,customerName);

        System.out.print("Enter Product ID : ");
        int productId=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name : ");
        String productName=sc.nextLine();

        System.out.print("Enter Product Price : ");
        double price=sc.nextDouble();

        Product product=
                new Product(productId,productName,price);

        System.out.print("Enter Order ID : ");
        int orderId=sc.nextInt();

        System.out.print("Enter Quantity : ");
        int quantity=sc.nextInt();

        Order order=
                new Order(orderId,customer,product,quantity);

        OrderDAO dao=new OrderDAO();

        dao.addCustomer(customer);
        dao.addProduct(product);
        dao.addOrder(order);

        System.out.println("\nOrder Details");
        dao.viewOrders();
    }
}