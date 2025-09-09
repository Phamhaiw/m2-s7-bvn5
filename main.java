package bvn;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> products = new ArrayList<>();

        do{
            System.out.println("\n--- QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Vui lòng chọn chức năng: ");
            int choice =  sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Nhập ID vật phẩm");
                    int id = sc.nextInt();
                    System.out.print("Nhập tên sản phẩm: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá sản phẩm: ");
                    double price = sc.nextDouble();
                    Product newProduct = new Product(id, name, price);
                    products.add(newProduct);
                    System.out.println("Đã thêm sản phẩm thành công!");
                    break;
                case 2:
                    System.out.println("\n--- Danh Sách Sản Phẩm ---");
                    for(int i=0;i<products.size();i++){
                        System.out.println(products.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID sản phẩm cần cập nhật: ");
                    int idToUpdate = sc.nextInt();
                    for (Product product : products) {
                        if (idToUpdate == product.getId()) {
                            System.out.print("Nhập tên mới: ");
                            String newName = sc.nextLine().trim();
                            product.setName(newName);
                            System.out.print("Nhập giá mới: ");
                            double newPrice = sc.nextDouble();
                            product.setPrice(newPrice);
                        } else {
                            System.out.println("Không tìm thấy sản phẩm với ID: " + idToUpdate);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID sản phẩm cần xóa: ");
                    int idToDelete = sc.nextInt();
                    for(Product p: products){
                        if (idToDelete == p.getId()) {
                            products.remove(idToDelete);
                            System.out.println("Sản phẩm đã được xóa thành công!");
                        } else {
                            System.out.println("Không tìm thấy sản phẩm với ID: " + idToDelete);
                        }
                    }
                    break;
                case 5: System.exit(0);
                    break;
                default:
                    System.out.println("Chức năng không tồn tại. Vui lòng chọn lại.");
            }
        } while(true);




    }
}