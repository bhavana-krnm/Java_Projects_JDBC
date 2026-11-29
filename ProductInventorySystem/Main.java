package ProductInventorySystem;

import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        ProductDAO dao=new ProductDAO();

        System.out.print("Enter Product ID: ");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name=sc.nextLine();

        System.out.print("Enter Category: ");
        String category=sc.nextLine();

        System.out.print("Enter Price: ");
        double price=sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock=sc.nextInt();

        Product p=new Product(id,name,category,price,stock);

        dao.addProduct(p);

        System.out.println("\nAll Products");
        dao.viewProducts();

        System.out.print("\nEnter Product ID to Search: ");
        int searchId=sc.nextInt();

        dao.searchProduct(searchId);

        System.out.print("\nEnter Product ID to Update: ");
        int updateId=sc.nextInt();

        System.out.print("Enter New Price: ");
        double newPrice=sc.nextDouble();

        dao.updateProduct(updateId,newPrice);

        dao.searchProduct(updateId);

        dao.lowStockProducts();

        System.out.print("\nEnter Product ID to Delete: ");
        int deleteId=sc.nextInt();

        dao.deleteProduct(deleteId);

        System.out.println("\nRemaining Products");
        dao.viewProducts();
    }
}
