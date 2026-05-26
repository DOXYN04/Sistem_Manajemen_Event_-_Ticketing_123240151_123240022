package dao;

import config.DatabaseConnection;
import model.Event;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class EventDAO {

    Connection conn =
            DatabaseConnection.getConnection();

    // LOAD TABLE
    public void loadTable(
            DefaultTableModel model) {

        try {

            String sql =
                "SELECT * FROM events";

            Statement st =
                conn.createStatement();

            ResultSet rs =
                st.executeQuery(sql);

            while(rs.next()) {

                model.addRow(new Object[]{

                    rs.getInt("id_event"),

                    rs.getString("nama_event"),

                    rs.getString("lokasi"),

                    rs.getString("tanggal"),

                    rs.getDouble("harga"),

                    rs.getInt("kuota")
                });
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // INSERT EVENT
    public void insertEvent(Event event) {

        try {

            String sql =
                "INSERT INTO events "
                + "(nama_event,lokasi,tanggal,harga,kuota) "
                + "VALUES (?,?,?,?,?)";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setString(
                    1,
                    event.getNamaEvent()
            );

            ps.setString(
                    2,
                    event.getLokasi()
            );

            ps.setString(
                    3,
                    event.getTanggal()
            );

            ps.setDouble(
                    4,
                    event.getHarga()
            );

            ps.setInt(
                    5,
                    event.getKuota()
            );

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // UPDATE EVENT
    public void updateEvent(Event event) {

        try {

            String sql =
                "UPDATE events SET "
                + "nama_event=?, "
                + "lokasi=?, "
                + "tanggal=?, "
                + "harga=?, "
                + "kuota=? "
                + "WHERE id_event=?";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setString(
                    1,
                    event.getNamaEvent()
            );

            ps.setString(
                    2,
                    event.getLokasi()
            );

            ps.setString(
                    3,
                    event.getTanggal()
            );

            ps.setDouble(
                    4,
                    event.getHarga()
            );

            ps.setInt(
                    5,
                    event.getKuota()
            );

            ps.setInt(
                    6,
                    event.getIdEvent()
            );

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    // DELETE EVENT
    public void deleteEvent(int id) {

        try {

            String sql =
                "DELETE FROM events "
                + "WHERE id_event=?";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}