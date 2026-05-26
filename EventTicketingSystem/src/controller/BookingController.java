package controller;

import dao.BookingDAO;
import javax.swing.JComboBox;

public class BookingController {

    BookingDAO dao = new BookingDAO();

    public void loadEvent(JComboBox combo) {
        dao.loadEvent(combo);
    }

    public double getHarga(String namaEvent) {
        return dao.getHargaEvent(namaEvent);
    }

    /**
     * Menangani proses booking tiket.
     * Melakukan validasi kuota, kalkulasi harga, simpan data, 
     * dan update sisa kuota di database.
     */
    public int booking(String namaEvent, int jumlah) {
        // 1. Ambil ID Event berdasarkan nama yang dipilih di UI
        int idEvent = dao.getIdEvent(namaEvent);

        // 2. Validasi Kuota
        int kuota = dao.getKuota(idEvent);
        if (jumlah > kuota) {
            // Melempar exception agar bisa ditangkap oleh JOptionPane di View
            throw new IllegalArgumentException("Kuota tidak mencukupi! Sisa kuota: " + kuota);
        }

        // 3. Kalkulasi Total Harga
        double harga = dao.getHargaEvent(namaEvent);
        double total = harga * jumlah;

        // 4. Simpan ke Database melalui DAO 
        // Method saveBooking sekarang mengembalikan ID generated asli dari DB
        int bookingId = dao.saveBooking(idEvent, jumlah, total);

        // 5. Update Kuota jika booking berhasil (ID > 0)
        if (bookingId > 0) {
            dao.kurangiKuota(idEvent, jumlah);
        }

        return bookingId;
    }
}