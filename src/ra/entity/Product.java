package ra.entity;

import java.util.Scanner;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private EnumStatus status;

    public Product(String productId, String productName, double price, EnumStatus status) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.status = status;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public EnumStatus getStatus() {
        return status;
    }

    public void setStatus(EnumStatus status) {
        this.status = status;
    }

    public void inputData(Scanner scanner, Product[] arrProd, int index){
        System.out.print("Mời nhâp id: ");
        this.productId = scanner.nextLine();
        System.out.print("Mời nhâp name: ");
        this.productName= scanner.nextLine();
        System.out.print("Mời nhâp price: ");
        this.price = Double.parseDouble(scanner.nextLine());
        System.out.print("Mời nhâp status (AVAILABLE, OUT_OF_STOCK, STOP_SELLING): ");
        this.status = EnumStatus.valueOf(scanner.nextLine());
        arrProd[index] = this;
    }
    public void displayData(){
        System.out.println("Tên sản phẩm là: " + this.productName);
        System.out.println("Giá sản phẩm là: " + this.price);
        System.out.println("Trạng thái sản phẩm là: " + this.status);
    }
}
