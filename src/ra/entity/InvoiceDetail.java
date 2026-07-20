package ra.entity;

import java.util.Scanner;

public class InvoiceDetail {
    private Product product ;
    private int quantity;
    private double subTotal;

    public InvoiceDetail(Product product, int quantity, double subTotal) {
        this.product = product;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }


    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    public void inputData(Scanner scanner, Product[] arrProd, int prodIndex){
        System.out.print("Mời nhâp index product: ");
        this.product = arrProd[prodIndex];
        System.out.print("Mời nhâp số lượng: ");
        this.quantity= Integer.parseInt(scanner.nextLine());
        this.subTotal = this.quantity * this.product.getPrice();
    }
    public void displayData(){
        System.out.println("Tổng tiền hóa đơn là: " + (this.product.getPrice() * this.quantity));
    }
}
