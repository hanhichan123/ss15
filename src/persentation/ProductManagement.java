package persentation;

import business.ProductBusiness;
import entity.Product;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("********************PRODUCT MANAGEMENT****************");
            System.out.println("1.Danh sách sản phẩm");
            System.out.println("2.Thêm mới sản phẩm");
            System.out.println("3.Cập nhật sản phẩm");
            System.out.println("4.Xóa sản phẩm");
            System.out.println("5.Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6.Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7.Thoát");
            System.out.println("Nhập vào lựa chọn từ 1 - 7");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    displayListProduct();
                    break;
                case 2:
                    addProduct(sc);
                    break;
                case 3:
                    updateProduct(sc);
                    break;
                case 4:
                    deleteProduct(sc);
                    break;
                case 5:
                    searchProduct(sc);
                    break;
                case 6:
                    sortProductPriceASC();
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1 - 7 ");
            }
        } while (true);
    }

    public static void displayListProduct() {
        // tạo ra danh sách để lấy danh sách tử bảng ProductBusiness
        List<Product> products = ProductBusiness.findAll();
        System.out.println("Danh sách sản phẩm : ");
        for (Product product : products) {
            System.out.println("----------------------");
            product.displayData();
            System.out.println("----------------------");
        }

    }
    public static void addProduct(Scanner sc) {
        System.out.println("Nhập thông tin sản phẩm : ");
        Product p = new Product();
        p.inputData(sc);
        if (ProductBusiness.addProduct(p)) {
            System.out.println("Thêm mới thành công !!! ");
        } else {
            System.err.println("Thêm mới sản phẩm thấy bại !");
        }
    }
    public static void updateProduct(Scanner sc) {
        System.out.println("Nhập vào mã sản phẩm cần sửa : ");
        int productID =  Integer.parseInt(sc.nextLine());

        Product product = ProductBusiness.findProductByID(productID);
        if (product != null) {
            System.out.println("Nhập vào thông tin mới của sản phẩm : ");
            product.inputData(sc);
            if (ProductBusiness.updateProduct(product)) {
                System.out.println("cập nhật thành công !");
            } else {
                System.err.println("Cập nhật thất bại !!!");
            }
        } else {
            System.err.println("Không tìm thấy sản phẩm cần sửa !");
        }
    }
    public static void deleteProduct(Scanner sc) {
        System.out.println("Nhập vào mã sản phẩm muốn xóa : ");
        int productID = Integer.parseInt(sc.nextLine());

        Product product = ProductBusiness.findProductByID(productID);
        if (product != null) {
           if (ProductBusiness.deleteProduct(productID)) {
               System.out.println("Xóa sản phẩm thành công !");
           }  else {
               System.err.println("Xóa sản phẩm thất bại !");
           }
        } else {
            System.err.println("Sản phẩm không tồn tại !");
        }
    }
    public static void searchProduct(Scanner sc) {
        System.out.println("Nhập vào tên sản phẩm cân tìm : ");
        String productName = sc.nextLine();
        List<Product> products = ProductBusiness.searchProduct(productName);
        System.out.println("Có " + products.size() + "Sản phẩm ");
        System.out.println("------------------------------------");
        for(Product product : products) {
            product.displayData();
        }
    }
    public static void sortProductPriceASC() {
        List<Product> products = ProductBusiness.findAll();
        // tăng dần
        products.stream().sorted(Comparator.comparing(Product::getProductPrice)).forEach(Product::displayData);

        // giảm dần
        products.stream().sorted(Comparator.comparing(Product::getProductPrice).reversed()).forEach(Product::displayData);

    }
}
