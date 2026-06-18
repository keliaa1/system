package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class BorrowingDAO {

    public void recordBorrow(int memberId, String isbn, LocalDate borrowDate) {
        String sql = "INSERT INTO borrowing_records (member_id, isbn, borrow_date) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, memberId);
            pstmt.setString(2, isbn);
            pstmt.setObject(3, borrowDate);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void recordReturn(int memberId, String isbn, LocalDate returnDate) {
        // Update the most recent borrowing record for this member and book that hasn't been returned yet
        String sql = "UPDATE borrowing_records SET return_date = ? " +
                     "WHERE member_id = ? AND isbn = ? AND return_date IS NULL";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setObject(1, returnDate);
            pstmt.setInt(2, memberId);
            pstmt.setString(3, isbn);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
