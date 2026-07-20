package ra.entity;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Invoice {
    private String invoiceId;
    private String customerName;
    private LocalDateTime invoiceDate;
    private InvoiceDetail[] invoiceDetails;
    private double totalAmount;


    public Invoice(String invoiceId, String customerName, LocalDateTime invoiceDate, InvoiceDetail[] invoiceDetails, double totalAmount) {
        this.invoiceId = invoiceId;
        this.customerName = customerName;
        this.invoiceDate = invoiceDate;
        this.invoiceDetails = invoiceDetails;
        this.totalAmount = totalAmount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDateTime getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDateTime invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public InvoiceDetail[] getInvoiceDetails() {
        return invoiceDetails;
    }

    public void setInvoiceDetails(InvoiceDetail[] invoiceDetails) {
        this.invoiceDetails = invoiceDetails;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void inputData(Scanner scanner, Invoice[] arrInvoice, int invoiceIndex, Product[] arrProd, int prodIndex){
        System.out.println("Mời nhập id: ");
        this.invoiceId = scanner.nextLine();
        System.out.println("Mời tên khách hàng: ");
        this.customerName = scanner.nextLine();
        System.out.println("Mời ngày lập hóa đơn: ");
        this.invoiceDate = LocalDateTime.parse(scanner.nextLine());
         arrInvoice[invoiceIndex] = this;
    }

    public double calculateTotalAmount(){
        for(InvoiceDetail invoiceDetail:invoiceDetails){
                this.totalAmount += invoiceDetail.getSubTotal();
        }
        return  this.totalAmount;
    }

    public void displayData(){
        System.out.println("Tổng tiền hóa đơn là: " + this.totalAmount);
    }
}
