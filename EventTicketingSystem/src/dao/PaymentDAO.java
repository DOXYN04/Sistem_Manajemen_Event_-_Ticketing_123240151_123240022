package dao;

import config.DatabaseConnection;
import java.sql.*;
import javax.swing.JComboBox;

public class PaymentDAO {

    Connection conn = DatabaseConnection.getConnection();

    // LOAD BOOKING ID
    public void loadBooking(JComboBox combo) {

        try {

            String sql =
                "SELECT id_booking FROM bookings";

            Statement st =
                conn.createStatement();

            ResultSet rs =
                st.executeQuery(sql);

            while(rs.next()) {
                System.out.println(
        rs.getInt("id_booking")
    );

                combo.addItem(
                        rs.getInt("id_booking")
                );
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // SAVE PAYMENT
    public void savePayment(
            int idBooking,
            String metode,
            String status) {

        try {

            String sql =
                "INSERT INTO payments VALUES(NULL,?,?,?)";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setInt(1, idBooking);
            ps.setString(2, metode);
            ps.setString(3, status);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}