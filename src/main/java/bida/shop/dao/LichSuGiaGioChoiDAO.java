package bida.shop.dao;

import bida.shop.entity.HistoryPriceTime;
import java.sql.*;
import java.util.*;
import database.JDBCUtil;
import javax.swing.JOptionPane;

public class LichSuGiaGioChoiDAO {

    public List<HistoryPriceTime> selectAll() {
        List<HistoryPriceTime> list = new ArrayList<>();
        String sql = "SELECT * FROM LichSuGiaGioChoi";

        try (Connection conn = JDBCUtil.getConnection()) {
            if (conn == null) {
                throw new SQLException("Không thể kết nối đến database!");
            }
            System.out.println("Kết nối thành công, thực thi truy vấn: " + sql);
            try (PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    HistoryPriceTime history = new HistoryPriceTime();
                    history.setMaLichSuGia(rs.getString("MaLichSuGia"));         // ✅ String
                    history.setMaBan(rs.getString("MaBan"));                     // ✅ String
                    history.setGiaCu(rs.getDouble("GiaCu"));                     // ✅ Double
                    history.setGiaMoi(rs.getDouble("GiaMoi"));                   // ✅ Double
                    history.setNgayCapNhat(rs.getTimestamp("NgayCapNhat"));     // ✅ Timestamp ~ Date
                    history.setMaNvThayDoi(rs.getString("MaNVThayDoi"));         // ✅ String
                    list.add(history);
                    System.out.println("Đọc: " + history.getMaLichSuGia() + ", " + history.getMaBan());
                }
            }
            System.out.println("Tổng số bản ghi: " + list.size());
        } catch (SQLException e) {
            System.out.println("Lỗi SQL: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Lỗi truy vấn: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.out.println("Lỗi khác: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Lỗi không xác định: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

        return list;
    }

    public void insert(HistoryPriceTime history) {
        String sql = "INSERT INTO LichSuGiaGioChoi (MaLichSuGia, MaBan, GiaCu, GiaMoi, NgayCapNhat, MaNVThayDoi) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, String.valueOf(history.getMaLichSuGia()));
            stmt.setString(2, String.valueOf(history.getMaBan()));
            stmt.setDouble(3, history.getGiaCu());
            stmt.setDouble(4, history.getGiaMoi());
            stmt.setTimestamp(5, new java.sql.Timestamp(history.getNgayCapNhat().getTime()));
            stmt.setString(6, String.valueOf(history.getMaNvThayDoi()));
            stmt.executeUpdate();
            System.out.println("Thêm mới thành công: " + history.getMaLichSuGia());
        } catch (SQLException e) {
            System.out.println("Lỗi SQL: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Lỗi khi thêm: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void update(HistoryPriceTime history) {
        String sql = "UPDATE LichSuGiaGioChoi SET MaBan = ?, GiaCu = ?, GiaMoi = ?, NgayCapNhat = ?, MaNVThayDoi = ? WHERE MaLichSuGia = ?";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, String.valueOf(history.getMaBan()));
            stmt.setDouble(2, history.getGiaCu());
            stmt.setDouble(3, history.getGiaMoi());
            stmt.setTimestamp(4, new java.sql.Timestamp(history.getNgayCapNhat().getTime()));
            stmt.setString(5, String.valueOf(history.getMaNvThayDoi()));
            stmt.setString(6, String.valueOf(history.getMaLichSuGia()));
            stmt.executeUpdate();
            System.out.println("Cập nhật thành công: " + history.getMaLichSuGia());
        } catch (SQLException e) {
            System.out.println("Lỗi SQL: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void delete(int maLichSuGia) {
        String sql = "DELETE FROM LichSuGiaGioChoi WHERE MaLichSuGia = ?";
        try (Connection conn = JDBCUtil.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, String.valueOf(maLichSuGia));
            stmt.executeUpdate();
            System.out.println("Xóa thành công: " + maLichSuGia);
        } catch (SQLException e) {
            System.out.println("Lỗi SQL: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Lỗi khi xóa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
