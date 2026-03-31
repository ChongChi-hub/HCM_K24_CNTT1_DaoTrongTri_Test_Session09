package productmanagement;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();
        int choice = 0;

        do {
            System.out.println("\n-----------Product Management--------------");
            System.out.println("1. Them moi san pham");
            System.out.println("2. Xem danh sach san pham");
            System.out.println("3. Cap nhat thong tin san pham");
            System.out.println("4. Xoa san pham");
            System.out.println("5. Thoat");
            System.out.println("----------------------");
            System.out.print("Lua chon cua ban: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n-Them san pham-");
                    System.out.print("Chon loai (1-Vat ly, 2-Ky thuat so): ");
                    int type = Integer.parseInt(scanner.nextLine());

                    System.out.print("Nhap ID: ");
                    String id = scanner.nextLine();

                    if (db.getProductById(id) != null) {
                        System.out.println("ID san pham da ton tai");
                        break;
                    }

                    System.out.print("Nhap ten: ");
                    String name = scanner.nextLine();

                    System.out.print("Nhap gia: ");
                    double price = Double.parseDouble(scanner.nextLine());

                    double extraAttr = 0;
                    if (type == 1) {
                        System.out.print("Nhap trong luong: ");
                        extraAttr = Double.parseDouble(scanner.nextLine());
                    } else if (type == 2) {
                        System.out.print("Nhap dung luong: ");
                        extraAttr = Double.parseDouble(scanner.nextLine());
                    } else {
                        System.out.println("Loai san pham ko hop le!");
                        break;
                    }

                    try {
                        Product newProduct = ProductFactory.createProduct(type, id, name, price, extraAttr);
                        db.addProduct(newProduct);
                        System.out.println("Them thanh cong!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;

                case 2:
                    List<Product> list = db.getAllProducts();
                    if (list.isEmpty()) {
                        System.out.println("\nDanh sach trong!");
                    } else {
                        System.out.println("\n-Danh sach san pham-");
                        for (Product p : list) {
                            p.displayInfor();
                        }
                    }
                    break;

                case 3:
                    // UPDATE
                    System.out.println("\n-Cap nhat-");
                    System.out.print("Nhap id: ");
                    String updateId = scanner.nextLine();
                    Product pUpdate = db.getProductById(updateId);

                    if (pUpdate == null) {
                        System.out.println("Khong tim thay san pham co id: " + updateId);
                    } else {
                        System.out.print("Nhap ten: ");
                        pUpdate.setName(scanner.nextLine());

                        System.out.print("Nhap gia: ");
                        pUpdate.setPrice(Double.parseDouble(scanner.nextLine()));


                        if (pUpdate instanceof PhysicalProduct) {
                            PhysicalProduct pp = (PhysicalProduct) pUpdate;
                            System.out.print("Nhap trong luong: ");
                            pp.setWeight(Double.parseDouble(scanner.nextLine()));
                        } else if (pUpdate instanceof DigitalProduct) {
                            DigitalProduct dp = (DigitalProduct) pUpdate;
                            System.out.print("Nhap dung luong): ");
                            dp.setSize(Double.parseDouble(scanner.nextLine()));
                        }
                        System.out.println("Thanh cong!");
                    }
                    break;

                case 4:
                    System.out.println("\n-Xoa san pham-");
                    System.out.print("Nhap id: ");
                    String deleteId = scanner.nextLine();

                    if (db.deleteProduct(deleteId)) {
                        System.out.println("Xoa thanh con");
                    } else {
                        System.out.println("Khong tim thay sp co ID: " + deleteId);
                    }
                    break;

                case 5:
                    System.out.println("thoat ctrinh!");
                    break;

                default:
                    System.out.println("Lua chon ko hop le");
            }
        } while (choice != 5);

        scanner.close();
    }
}