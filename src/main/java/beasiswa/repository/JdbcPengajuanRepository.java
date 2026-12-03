package beasiswa.repository;

import beasiswa.model.Pengajuan;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Implementasi repository dengan MariaDB lewat JDBC.
 * Konfigurasi dibaca dari environment variable DB_URL, DB_USER, DB_PASS.
 */
public class JdbcPengajuanRepository implements PengajuanRepository {
    private static final String URL =
        System.getenv().getOrDefault("DB_URL", "jdbc:mariadb://localhost:3306/beasiswa_db");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("DB_PASS", "");

    @Override
    public int simpan(Pengajuan p) {
        String sql = "INSERT INTO pengajuan (nama, nim, email, ipk, alasan) VALUES (?,?,?,?,?)";
        try (Connection c = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNim());
            ps.setString(3, p.getEmail());
            ps.setDouble(4, p.getIpk());
            ps.setString(5, p.getAlasan());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Gagal menyimpan: " + e.getMessage(), e);
        }
    }
}
