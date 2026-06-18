package dao;

import model.Member;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MemberDAO {

    public void insertMember(Member member) {
        String sql = "INSERT INTO members (member_id, name) VALUES (?, ?) ON CONFLICT (member_id) DO NOTHING";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, member.getMemberId());
            pstmt.setString(2, member.getName());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
