package model;

public class Event {

    private int idEvent;

    private String namaEvent;

    private String lokasi;

    private String tanggal;

    private double harga;

    private int kuota;

    // CONSTRUCTOR KOSONG
    public Event() {

    }

    // OVERLOADING 1
    public Event(String namaEvent) {

        this.namaEvent = namaEvent;
    }

    // OVERLOADING 2
    public Event(
            String namaEvent,
            String lokasi) {

        this.namaEvent = namaEvent;
        this.lokasi = lokasi;
    }

    // OVERLOADING 3
    public Event(
            String namaEvent,
            String lokasi,
            String tanggal,
            double harga,
            int kuota) {

        this.namaEvent = namaEvent;
        this.lokasi = lokasi;
        this.tanggal = tanggal;
        this.harga = harga;
        this.kuota = kuota;
    }

    // GETTER & SETTER
    public int getIdEvent() {

        return idEvent;
    }

    public void setIdEvent(int idEvent) {

        this.idEvent = idEvent;
    }

    public String getNamaEvent() {

        return namaEvent;
    }

    public void setNamaEvent(String namaEvent) {

        this.namaEvent = namaEvent;
    }

    public String getLokasi() {

        return lokasi;
    }

    public void setLokasi(String lokasi) {

        this.lokasi = lokasi;
    }

    public String getTanggal() {

        return tanggal;
    }

    public void setTanggal(String tanggal) {

        this.tanggal = tanggal;
    }

    public double getHarga() {

        return harga;
    }

    public void setHarga(double harga) {

        this.harga = harga;
    }

    public int getKuota() {

        return kuota;
    }

    public void setKuota(int kuota) {

        this.kuota = kuota;
    }
}