package bida.shop.dao;

import java.sql.*;
import java.util.*;
import bida.shop.entity.Ban;
import database.JDBCUtil;

public class BanDAO {

    public List<Ban> selectAll() {
        List<Ban> list = new ArrayList<>();
        String sql = "SELECT * FROM Ban";

        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Ban ban = new Ban();
                ban.setMaBan(rs.getString("MaBan"));
                ban.setTenBan(rs.getString("TenBan"));
                ban.setGiaGioChoi(rs.getFloat("GiaBan"));
                ban.setTrangThai(rs.getString("TrangThaiBan"));
                list.add(ban);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
     // ✅ UPDATE
    public boolean update(Ban ban) {
        String sql = """
            UPDATE Ban 
            SET TenBan = ?, GiaBan = ?, TrangThaiBan = ?
            WHERE MaBan = ?
        """;

        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ban.getTenBan());
            ps.setDouble(2, ban.getGiaGioChoi());
            ps.setString(3, ban.getTrangThai());
            ps.setString(4, ban.getMaBan());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ DELETE
    public boolean delete(String maBan) {
        String sql = "DELETE FROM Ban WHERE MaBan = ?";

        try (Connection conn = JDBCUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maBan);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean insert(Ban ban) {
        String sql = "INSERT INTO Ban (MaBan, TenBan, GiaBan, TrangThaiBan) VALUES (?, ?, ?, ?)";
        try (
            Connection conn = JDBCUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, ban.getMaBan());
            ps.setString(2, ban.getTenBan());
            ps.setFloat(3, ban.getGiaGioChoi());
            ps.setString(4, ban.getTrangThai());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}