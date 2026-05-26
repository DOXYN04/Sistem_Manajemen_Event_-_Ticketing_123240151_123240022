package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import thread.ClockThread;

        

public class DashboardView extends JFrame {

    JLabel title =
            new JLabel("EVENT TICKETING DASHBOARD");

    JLabel lblClock =
            new JLabel();

    JButton btnEvent =
            new JButton("Manage Event");

    JButton btnBooking =
            new JButton("Booking");

    JButton btnPayment =
            new JButton("Payment");

    JButton btnLogout =
            new JButton("Logout");
    
    public DashboardView() {

        setTitle("Dashboard Admin");

        setSize(800,500);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        title.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        title.setBounds(180,40,500,40);
        lblClock.setBounds(650,20,100,30);

add(lblClock);

        btnEvent.setBounds(280,120,200,40);

        btnBooking.setBounds(280,180,200,40);

        btnPayment.setBounds(280,240,200,40);

        btnLogout.setBounds(280,300,200,40);

        add(title);

        add(btnEvent);
        add(btnBooking);
        add(btnPayment);
        add(btnLogout);

        // ACTION MANAGE EVENT
        btnEvent.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new EventView();
            }
        });

        // ACTION BOOKING
        btnBooking.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new BookingView();
            }
        });

        // ACTION PAYMENT
        btnPayment.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                new PaymentView();
            }
        });

        // ACTION LOGOUT
        btnLogout.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                int confirm = JOptionPane.showConfirmDialog(
                        null,
                        "Yakin logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if(confirm == JOptionPane.YES_OPTION) {

                    new LoginView();

                    dispose();
                }
            }
        });

       ClockThread clock =
        new ClockThread(lblClock);

clock.start();

setVisible(true);
    }
}