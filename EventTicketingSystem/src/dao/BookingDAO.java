package dao;

import config.DatabaseConnection;
import java.sql.*;
import javax.swing.JComboBox;

public class BookingDAO {

    Connection conn = DatabaseConnection.getConnection();

    // LOAD EVENT KE COMBOBOX
    public void loadEvent(JComboBox combo) {
        try {
            String sql = "SELECT nama_event FROM events";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            combo.removeAllItems(); // Tambahan: bersihkan combo sebelum isi agar tidak double
            while(rs.next()) {
                combo.addItem(rs.getString("nama_event"));
            }
        } catch (Exception e) {
            System.out.println("Error Load Event: " + e.getMessage());
        }
    }

    // AMBIL HARGA EVENT
    public double getHargaEvent(String namaEvent) {
        double harga = 0;
        try {
            String sql = "SELECT harga FROM events WHERE nama_event=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, namaEvent);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                harga = rs.getDouble("harga");
            }
        } catch (Exception e) {
            System.out.println("Error Get Harga: " + e.getMessage());
        }
        return harga;
    }

    // AMBIL ID EVENT
    public int getIdEvent(String namaEvent) {
        int id = 0;
        try {
            String sql = "SELECT id_event FROM events WHERE nama_event=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, namaEvent);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                id = rs.getInt("id_event");
            }
        } catch (Exception e) {
            System.out.println("Error Get ID Event: " + e.getMessage());
        }
        return id;
    }

    /**
     * SIMPAN BOOKING (VERSI TERBARU)
     * Mengembalikan ID yang baru saja dibuat oleh database
     */
    public int saveBooking(int idEvent, int jumlah, double total) {
        int generatedId = 0;
        // Gunakan nama kolom agar lebih aman jika struktur tabel berubah
        String sql = "INSERT INTO bookings (id_user, id_event, jumlah_tiket, total_harga) VALUES (1, ?, ?, ?)";

        try {
            // Tambahkan flag Statement.RETURN_GENERATED_KEYS
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, idEvent);
            ps.setInt(2, jumlah);
            ps.setDouble(3, total);

            ps.executeUpdate();

            // Ambil ID yang digenerate otomatis oleh MySQL
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1);
            }

            System.out.println("INSERT BERHASIL, ID: " + generatedId);

        } catch (Exception e) {
            System.out.println("Error Save Booking: " + e.getMessage());
        }
        return generatedId; // Return ID ke controller
    }

    // KURANGI KUOTA
    public void kurangiKuota(int idEvent, int jumlah) {
        try {
            String sql = "UPDATE events SET kuota = kuota - ? WHERE id_event=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, jumlah);
            ps.setInt(2, idEvent);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Kurangi Kuota: " + e.getMessage());
        }
    }

    // AMBIL KUOTA
    public int getKuota(int idEvent) {
        int kuota = 0;
        try {
            String sql = "SELECT kuota FROM events WHERE id_event=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idEvent);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                kuota = rs.getInt("kuota");
            }
        } catch (Exception e) {
            System.out.println("Error Get Kuota: " + e.getMessage());
        }
        return kuota;
    }
    
    // Method getLastBookingId bisa dihapus jika sudah menggunakan return di saveBooking
}