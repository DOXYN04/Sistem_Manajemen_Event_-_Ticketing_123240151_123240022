package view;

import controller.LoginController;
import javax.swing.*;
import java.awt.event.*;

public class LoginView extends JFrame {

    JLabel lblUser = new JLabel("Username");
    JLabel lblPass = new JLabel("Password");

    JTextField txtUser = new JTextField();
    JPasswordField txtPass = new JPasswordField();

    JButton btnLogin = new JButton("Login");

    LoginController controller =
            new LoginController();

    public LoginView() {

        setTitle("Login");

        setSize(400,300);

        setLayout(null);

        lblUser.setBounds(50,50,100,30);
        txtUser.setBounds(150,50,150,30);

        lblPass.setBounds(50,100,100,30);
        txtPass.setBounds(150,100,150,30);

        btnLogin.setBounds(150,160,100,30);

        add(lblUser);
        add(txtUser);

        add(lblPass);
        add(txtPass);

        add(btnLogin);

        btnLogin.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                String username = txtUser.getText();

                String password =
                        String.valueOf(txtPass.getPassword());

                boolean login =
                        controller.login(username, password);

                if(login) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Login Berhasil"
                    );

                    new DashboardView();

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Username / Password Salah"
                    );
                }
            }
        });

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setVisible(true);
    }
}