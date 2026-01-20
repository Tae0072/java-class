package Server;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class ProductRepository {

    Connection conn = DBConnection.getConnection();

    // 저장
    public void save(String name, int price, int qty) {
        String sql = "INSERT INTO product(name, price, qty) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, price);
            ps.setInt(3, qty);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("SQL Error", e);
        }
    }

    // 단건 조회
    public Product findById(int id) {
        String sql = "SELECT * FROM product WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("price"),
                        rs.getInt("qty")
                );
            }

            return null; // 없으면 null → Service에서 예외 처리

        } catch (Exception e) {
            throw new RuntimeException("SQL Error", e);
        }
    }

    // 전체 조회
    public List<Product> findAll() {
        String sql = "SELECT * FROM product";
        List<Product> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("price"),
                        rs.getInt("qty")
                ));
            }

            return list;

        } catch (Exception e) {
            throw new RuntimeException("SQL Error", e);
        }
    }

    // 삭제
    public void deleteById(int id) {
        String sql = "DELETE FROM product WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int result = ps.executeUpdate();

            if (result == 0) {
                throw new RuntimeException("id not found");
            }

        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("SQL Error", e);
        }
    }
}
