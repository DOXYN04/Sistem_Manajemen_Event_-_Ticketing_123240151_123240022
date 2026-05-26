package view;

import controller.BookingController;
import javax.swing.*;
import java.awt.event.*;

public class BookingView extends JFrame {

    JLabel lblEvent =
            new JLabel("Pilih Event");

    JLabel lblJumlah =
            new JLabel("Jumlah Tiket");

    JComboBox<String> comboEvent =
            new JComboBox<>();

    JTextField txtJumlah =
            new JTextField();

    JLabel lblTotal =
            new JLabel("Total : 0");

    JButton btnHitung =
            new JButton("Hitung");

    JButton btnBooking =
            new JButton("Booking");

    BookingController controller =
            new BookingController();

    double totalHarga = 0;

    public BookingView() {

        setTitle("Booking Ticket");

        setSize(500,400);

        setLayout(null);

        setLocationRelativeTo(null);

        lblEvent.setBounds(40,50,120,30);

        comboEvent.setBounds(170,50,200,30);

        lblJumlah.setBounds(40,100,120,30);

        txtJumlah.setBounds(170,100,200,30);

        btnHitung.setBounds(80,170,120,40);

        btnBooking.setBounds(220,170,120,40);

        lblTotal.setBounds(170,230,200,30);

        add(lblEvent);
        add(comboEvent);

        add(lblJumlah);
        add(txtJumlah);

        add(btnHitung);
        add(btnBooking);

        add(lblTotal);

        controller.loadEvent(comboEvent);

        // HITUNG TOTAL
        btnHitung.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String namaEvent =
                            comboEvent
                            .getSelectedItem()
                            .toString();

                    int jumlah =
                            Integer.parseInt(
                                    txtJumlah.getText()
                            );

                    double harga =
                            controller.getHarga(namaEvent);

                    totalHarga =
                            harga * jumlah;

                    lblTotal.setText(
                            "Total : Rp " + totalHarga
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Input jumlah tiket dengan benar"
                    );
                }
            }
        });

        // BOOKING
        btnBooking.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String namaEvent =
                            comboEvent
                            .getSelectedItem()
                            .toString();

                    int jumlah =
                            Integer.parseInt(
                                    txtJumlah.getText()
                            );

                    int bookingId =
                            controller.booking(
                                    namaEvent,
                                    jumlah
                            );

                    JOptionPane.showMessageDialog(
                            null,
                            "Booking Berhasil"
                            + "\nID Booking : "
                            + bookingId
                            + "\nTotal Harga : Rp "
                            + totalHarga
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }
            }
        });

        setVisible(true);
    }
}