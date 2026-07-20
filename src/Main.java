import java.util.Scanner;

///
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int chose;
        do {
            System.out.println("==================== QUẢN LÝ HÓA ĐƠN ====================");
            System.out.println("1. Quản lý sản phẩm");
            System.out.println("2. Quản lý hóa đơn");
            System.out.println("3. Báo cáo doanh thu");
            System.out.println("4. Thoát");
            System.out.println("========================================================");
            System.out.print("Lựa chọn của bạn: ");
            chose = Integer.parseInt(scanner.nextLine());
            switch (chose){
                case 1:
                    System.out.println("==================== QUẢN LÝ SẢN PHẨM ====================");
                    System.out.println("1. Thêm sản phẩm");
                    System.out.println("2. Hiển thị danh sách sản phẩm");
                    System.out.println("3. Cập nhật thông tin sản phẩm");
                    System.out.println("4. Xóa sản phẩm (nếu chưa có trong hóa đơn nào)");
                    System.out.println("5. Tìm kiếm sản phẩm theo tên");
                    System.out.println("6. Thoát");
                    System.out.println("=========================================================");
                    System.out.print("Lựa chọn của bạn: ");
                    break;
                case 2:
                    System.out.println("==================== QUẢN LÝ HÓA ĐƠN ====================");
                    System.out.println("1. Thêm hóa đơn");
                    System.out.println("2. Hiển thị danh sách hóa đơn");
                    System.out.println("3. Cập nhật thông tin hóa đơn");
                    System.out.println("4. Xóa hóa đơn");
                    System.out.println("5. Tìm hóa đơn theo mã");
                    System.out.println("6. Tìm hóa đơn theo tên khách hàng");
                    System.out.println("7. Thoát");
                    System.out.println("========================================================");
                    System.out.print("Lựa chọn của bạn: ");
                    break;
                case 3:
                    System.out.println("==================== QUẢN LÝ DOANH THU ====================");
                    System.out.println("1. Tính tổng doanh thu tất cả hóa đơn");
                    System.out.println("2. Tìm hóa đơn có giá trị lớn nhất");
                    System.out.println("3. Thống kê số hóa đơn theo khoảng ngày (nhập từ - đến)");
                    System.out.println("4. Thống kê tổng doanh thu theo khoảng ngày");
                    System.out.println("5. Thoát");
                    System.out.println("==========================================================");
                    System.out.print("Lựa chọn của bạn: ");
                    break;
                default:
                    break;
            }
        }
        while(chose !=4);
    }
}
