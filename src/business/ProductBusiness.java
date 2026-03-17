package business;

import entity.Product;
import util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ProductBusiness {
    public static List<Product> findAll() {
        Connection conn = null;
        CallableStatement stmt =  null;
        List<Product>  products = new ArrayList<>();


        try {
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call sp_get_all_product()}");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setProductCreated(rs.getDate("product_created"));
                product.setProductCatalog(rs.getString("product_catalog"));
                product.setProductStatus(rs.getBoolean("product_status"));
                products.add(product);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return  products;
    }
    public static boolean addProduct(Product product) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            // mở kết nối
            conn = ConnectionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call sp_add_product(?,?,?,?,?,?)}");
            stmt.setString(1,product.getProductName());
            stmt.setFloat(2,product.getProductPrice());
            stmt.setString(3,product.getProductTitle());
            stmt.setDate(4,  new java.sql.Date(product.getProductCreated().getTime()));
            stmt.setString(5,product.getProductCatalog());
            stmt.setBoolean(6, product.isProductStatus());
            stmt.executeUpdate();
            conn.commit();
           return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return false;
    }
    public static Product findProductByID(int productID) {
        Connection conn = null;
        CallableStatement stmt =  null;
        Product  product = null;


        try {
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call sp_find_product_by_product_id(?)}");
            stmt.setInt(1,productID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                product = new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setProductCreated(rs.getDate("product_created"));
                product.setProductCatalog(rs.getString("product_catalog"));
                product.setProductStatus(rs.getBoolean("product_status"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return  product;
    }
    public static boolean updateProduct(Product product) {
        Connection conn = null;
        CallableStatement stmt = null;

        try {
            conn = ConnectionDB.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareCall("{call sp_update_product(?,?,?,?,?,?,?)}");
            stmt.setInt(1,product.getProductId());
            stmt.setString(2,product.getProductName());
            stmt.setFloat(3,product.getProductPrice());
            stmt.setString(4,product.getProductTitle());
            stmt.setDate(5,  new java.sql.Date(product.getProductCreated().getTime()));
            stmt.setString(6,product.getProductCatalog());
            stmt.setBoolean(7, product.isProductStatus());
            stmt.executeUpdate();
            conn.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn);
        }
        return false;
    }
    public static boolean deleteProduct(int productID) {
        Connection conn = null;
        CallableStatement stmt = null;

        try {
            conn =  ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call sp_delete_product(?)}");
            stmt.setInt(1,productID);
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally  {
            ConnectionDB.closeConnection(conn);
        }
        return false;
    }
    public static List<Product> searchProduct (String productName) {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Product> products = new ArrayList<>();
        try {
            conn = ConnectionDB.getConnection();
            stmt = conn.prepareCall("{call sp_find_product_by_product_name(?)}");
            stmt.setString(1, productName);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Product product = new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setProductCreated(rs.getDate("product_created"));
                product.setProductCatalog(rs.getString("product_catalog"));
                product.setProductStatus(rs.getBoolean("product_status"));
                products.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn);
        }
        return  products;
    }
}
