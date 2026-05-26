package controller;

import dao.EventDAO;
import model.Event;
import javax.swing.table.DefaultTableModel;

public class EventController {

    EventDAO dao = new EventDAO();

    // LOAD TABLE
    public void loadTable(DefaultTableModel model) {

        dao.loadTable(model);
    }

    // INSERT EVENT
    public void insertEvent(
            String nama,
            String lokasi,
            String tanggal,
            double harga,
            int kuota) {

        Event event = new Event();

        event.setNamaEvent(nama);
        event.setLokasi(lokasi);
        event.setTanggal(tanggal);
        event.setHarga(harga);
        event.setKuota(kuota);

        dao.insertEvent(event);
    }

    // UPDATE EVENT
    public void updateEvent(
            int id,
            String nama,
            String lokasi,
            String tanggal,
            double harga,
            int kuota) {

        Event event = new Event();

        event.setIdEvent(id);
        event.setNamaEvent(nama);
        event.setLokasi(lokasi);
        event.setTanggal(tanggal);
        event.setHarga(harga);
        event.setKuota(kuota);

        dao.updateEvent(event);
    }

    // DELETE EVENT
    public void deleteEvent(int id) {

        dao.deleteEvent(id);
    }
}