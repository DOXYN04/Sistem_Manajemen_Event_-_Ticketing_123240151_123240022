package view;

import controller.PaymentController;
import javax.swing.*;
import java.awt.event.*;
import payment.*;

public class PaymentView extends JFrame {

    JLabel lblBooking =
            new JLabel("ID Booking");

    JLabel lblMetode =
            new JLabel("Metode");

    JComboBox comboBooking =
            new JComboBox();

    JComboBox comboMetode =
            new JComboBox();

    JButton btnBayar =
            new JButton("Bayar");

    PaymentController controller =
            new PaymentController();

    public PaymentView() {

        setTitle("Payment");

        setSize(500,350);

        setLayout(null);

        setLocationRelativeTo(null);

        lblBooking.setBounds(50,50,100,30);

        comboBooking.setBounds(170,50,200,30);

        lblMetode.setBounds(50,110,100,30);

        comboMetode.setBounds(170,110,200,30);

        btnBayar.setBounds(170,190,120,40);

        add(lblBooking);
        add(comboBooking);

        add(lblMetode);
        add(comboMetode);

        add(btnBayar);

        // LOAD DATA BOOKING
        controller.loadBooking(comboBooking);

        // METODE PEMBAYARAN
        comboMetode.addItem("Cash");
        comboMetode.addItem("Transfer");
        comboMetode.addItem("E-Wallet");

        // BUTTON BAYAR
      btnBayar.addActionListener(new ActionListener() {

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            int idBooking =
                    Integer.parseInt(
                            comboBooking
                            .getSelectedItem()
                            .toString()
                    );

            String metode =
                    comboMetode
                    .getSelectedItem()
                    .toString();

            // SIMPAN PAYMENT KE DATABASE
            controller.payment(
                    idBooking,
                    metode
            );

            // POLYMORPHISM
            PaymentMethod payment;

            if(metode.equals("Cash")) {

                payment =
                        new CashPayment(100000);

            } else if(metode.equals("Transfer")) {

                payment =
                        new TransferPayment(100000);

            } else {

                payment =
                        new EWalletPayment(100000);
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Pembayaran Berhasil"
                    + "\n"
                    + payment.getPaymentDetail()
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