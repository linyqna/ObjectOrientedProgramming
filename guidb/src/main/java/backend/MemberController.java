package backend;

import java.sql.*;
import java.util.ArrayList;

public class MemberController {
    public static boolean add(Member m) {
        String sql = "INSERT INTO member (name, address, no_hp, jenis_member, email, tanggal_daftar, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getNoHp());
            ps.setString(4, m.getTypeMember());
            ps.setString(5, m.getEmail());
            ps.setDate(6, Date.valueOf(m.getTanggalDaftar())); // Format YYYY-MM-DD
            ps.setString(7, m.getStatus());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error added: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Member> getAll() {
        ArrayList<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member ORDER BY id ASC";
        try (Connection conn = KoneksiDB.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("no_hp"),
                    rs.getString("jenis_member"),
                    rs.getString("email"),
                    rs.getString("tanggal_daftar"),
                    rs.getString("status")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error displayed: " + e.getMessage());
        }
        return list;
    }

    public static boolean update(Member m) {
        String sql = "UPDATE member SET name=?, address=?, no_hp=?, jenis_member=?, email=?, tanggal_daftar=?, status=? WHERE id=?";
        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getName());
            ps.setString(2, m.getAddress());
            ps.setString(3, m.getNoHp());
            ps.setString(4, m.getTypeMember());
            ps.setString(5, m.getEmail());
            ps.setDate(6, Date.valueOf(m.getTanggalDaftar()));
            ps.setString(7, m.getStatus());
            ps.setInt(8, m.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error update: " + e.getMessage());
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM member WHERE id=?";
        try (Connection conn = KoneksiDB.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error delete: " + e.getMessage());
            return false;
        }
    }
}