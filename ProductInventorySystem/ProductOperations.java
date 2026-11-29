package ProductInventorySystem;

interface ProductOperations{
    void addProduct(Product p);
    void viewProducts();
    void searchProduct(int productId);
    void updateProduct(int productId,double price);
    void deleteProduct(int productId);
}