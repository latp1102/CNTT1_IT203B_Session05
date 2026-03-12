package mini.ui;

import mini.model.Food;
import mini.model.MenuItem;
import mini.repository.MenuRepository;
import mini.repository.OrderRepository;
import mini.service.MenuService;
import mini.service.OrderService;
import mini.service.StatisticService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MenuRepository menuRepo = new MenuRepository();
        OrderRepository orderRepo = new OrderRepository();
        MenuService menuService = new MenuService(menuRepo);
        OrderService orderService = new OrderService(orderRepo);
        StatisticService statisticService = new StatisticService(orderRepo);
        int luaChon;
        do {
            System.out.println("\n===== QUẢN LÝ CỬA HÀNG ĐỒ ĂN NHANH =====");
            System.out.println("1. Thêm món ăn");
            System.out.println("2. Hiển thị thực đơn");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem tổng doanh thu");
            System.out.println("5. Thoát");
            System.out.print("Nhập lựa chọn: ");
            luaChon = sc.nextInt();
            switch (luaChon) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nhập ID món ăn: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên món ăn: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá: ");
                    double price = sc.nextDouble();
                    menuService.addItem(new Food(id, name, price));
                    System.out.println("Thêm món ăn thành công!");
                    break;
                case 2:
                    for (MenuItem item : menuService.getAll()) {
                        System.out.println(item);
                    }
                    break;
                case 3:
                    sc.nextLine();
                    System.out.print("Nhập ID đơn hàng: ");
                    String orderId = sc.nextLine();
                    orderService.createOrder(orderId);
                    System.out.println("Tạo đơn hàng thành công");
                    break;

                case 4:
                    System.out.println("Tổng doanh thu: " + statisticService.calculateRevenue());
                    break;
                case 5:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
                    break;
            }
        } while (luaChon != 5);
    }
}