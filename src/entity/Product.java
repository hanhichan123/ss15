package entity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Product {
    private int  productId;
    private String productName;
    private float productPrice;
    private String productTitle;
    private Date productCreated;
    private String productCatalog;
    private boolean productStatus;

    public Product() {
    }

    public Product(int productId, String productName, float productPrice, String productTitle, Date productCreated, String productCatalog, boolean productStatus) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.productCreated = productCreated;
        this.productCatalog = productCatalog;
        this.productStatus = productStatus;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public Date getProductCreated() {
        return productCreated;
    }

    public void setProductCreated(Date productCreated) {
        this.productCreated = productCreated;
    }

    public String getProductCatalog() {
        return productCatalog;
    }

    public void setProductCatalog(String productCatalog) {
        this.productCatalog = productCatalog;
    }

    public boolean isProductStatus() {
        return productStatus;
    }

    public void setProductStatus(boolean productStatus) {
        this.productStatus = productStatus;
    }

    public void inputData (Scanner sc) {
        System.out.println("Nhập vào tên Sản phẩm : ");
        this.productName =  sc.nextLine();
        System.out.println("Nhập vào giá Sản phẩm : ");
        this.productPrice = Float.parseFloat(sc.nextLine());
        System.out.println("Nhập vào tiêu đề sản phẩm : ");
        this.productTitle = sc.nextLine();
        System.out.println("Nhập vào ngày tạo sản phẩm : (dd/MM/yyyy)");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            this.productCreated = sdf.parse(sc.nextLine());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Nhập vào danh mục : ");
        this.productCatalog = sc.nextLine();
        System.out.println("Nhập vào trạng thái : (true or false)");
        this.productStatus = Boolean.parseBoolean(sc.nextLine());
    }

    public void displayData() {
        System.out.println("ID : " + this.productId);
        System.out.println("Product Name : " + this.productName);
        System.out.println("Product Price : " + this.productPrice);
        System.out.println("Product Title : " + this.productTitle);
        System.out.println("Product Created : " + this.productCreated);
        System.out.println("Product Catalog : " + this.productCatalog);
        System.out.println("Product Status : " + (this.productStatus?"Active":"Inactive"));
    }
}
