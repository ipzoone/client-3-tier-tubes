package api;

import model.Barang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangApiClient {

    private Connection connection;

    // ================= KONSTRUKTOR =================
    public BarangApiClient() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // GANTI sesuai konfigurasi MySQL kamu
            String url = "jdbc:mysql://localhost:3306/gudang_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String pass = "";

            connection = DriverManager.getConnection(url, user, pass);
            createTableIfNotExists();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= CREATE TABLE =================
    private void createTableIfNotExists() {
        String sql = """
            CREATE TABLE IF NOT EXISTS barang (
                id INT AUTO_INCREMENT PRIMARY KEY,
                kode_barang VARCHAR(50) NOT NULL,
                nama_barang VARCHAR(100) NOT NULL,
                kategori VARCHAR(50),
                stok INT DEFAULT 0,
                harga DECIMAL(12,2) DEFAULT 0.00
            )
        """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= GET ALL =================
    public List<Barang> getAllBarang() {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang ORDER BY id";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= CREATE =================
    public boolean createBarang(Barang barang) {
    String sql = """
        INSERT INTO barang
        (kode_barang, nama_barang, kategori, stok, harga)
        VALUES (?, ?, ?, ?, ?)
    """;

    try (PreparedStatement ps =
            connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        ps.setString(1, barang.getKodeBarang());
        ps.setString(2, barang.getNamaBarang());
        ps.setString(3, barang.getKategori());
        ps.setInt(4, barang.getStok());
        ps.setBigDecimal(5, java.math.BigDecimal.valueOf(barang.getHarga()));

        int affected = ps.executeUpdate();

        if (affected > 0) {
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                barang.setId(rs.getInt(1)); // 🔥 ID MASUK KE OBJECT
            }
            return true;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}


    // ================= UPDATE =================
    public boolean updateBarang(Barang barang) {
        String sql = """
            UPDATE barang SET
                kode_barang = ?,
                nama_barang = ?,
                kategori = ?,
                stok = ?,
                harga = ?
            WHERE id = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, barang.getKodeBarang());
            ps.setString(2, barang.getNamaBarang());
            ps.setString(3, barang.getKategori());
            ps.setInt(4, barang.getStok());
            ps.setBigDecimal(5, java.math.BigDecimal.valueOf(barang.getHarga()));
            ps.setInt(6, barang.getId());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= DELETE =================
    public boolean deleteBarang(int id) {
        String sql = "DELETE FROM barang WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================= SEARCH =================
    public List<Barang> searchBarang(String keyword) {
        List<Barang> list = new ArrayList<>();
        String sql = """
            SELECT * FROM barang
            WHERE kode_barang LIKE ?
               OR nama_barang LIKE ?
               OR kategori LIKE ?
            ORDER BY id
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= MAPPER =================
    private Barang mapResultSet(ResultSet rs) throws SQLException {
        return new Barang(
                rs.getInt("id"),
                rs.getString("kode_barang"),
                rs.getString("nama_barang"),
                rs.getString("kategori"),
                rs.getInt("stok"),
                rs.getDouble("harga")
        );
    }

    // ================= CLOSE =================
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed())
                connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
