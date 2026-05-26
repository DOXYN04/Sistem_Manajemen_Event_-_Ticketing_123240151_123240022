package view;

import controller.EventController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;

public class EventView extends JFrame {

    JLabel lblNama =
            new JLabel("Nama Event");

    JLabel lblLokasi =
            new JLabel("Lokasi");

    JLabel lblTanggal =
            new JLabel("Tanggal");

    JLabel lblHarga =
            new JLabel("Harga");

    JLabel lblKuota =
            new JLabel("Kuota");

    JTextField txtNama =
            new JTextField();

    JTextField txtLokasi =
            new JTextField();

    JTextField txtTanggal =
            new JTextField();

    JTextField txtHarga =
            new JTextField();

    JTextField txtKuota =
            new JTextField();

    JButton btnTambah =
            new JButton("Tambah");

    JButton btnUpdate =
            new JButton("Update");

    JButton btnDelete =
            new JButton("Delete");

    JButton btnPrint =
            new JButton("Print Report");

    JButton btnExport =
            new JButton("Export TXT");

    JTable tableEvent =
            new JTable();

    JScrollPane scroll =
            new JScrollPane(tableEvent);

    DefaultTableModel model =
            new DefaultTableModel();

    EventController controller =
            new EventController();

    int selectedId = 0;

    public EventView() {

        setTitle("Manage Event");

        setSize(950,550);

        setLayout(null);

        setLocationRelativeTo(null);

        // LABEL
        lblNama.setBounds(30,30,100,30);
        lblLokasi.setBounds(30,70,100,30);
        lblTanggal.setBounds(30,110,100,30);
        lblHarga.setBounds(30,150,100,30);
        lblKuota.setBounds(30,190,100,30);

        // TEXTFIELD
        txtNama.setBounds(120,30,200,30);
        txtLokasi.setBounds(120,70,200,30);
        txtTanggal.setBounds(120,110,200,30);
        txtHarga.setBounds(120,150,200,30);
        txtKuota.setBounds(120,190,200,30);

        // BUTTON
        btnTambah.setBounds(30,260,120,40);

        btnUpdate.setBounds(170,260,120,40);

        btnDelete.setBounds(310,260,120,40);

        btnPrint.setBounds(450,260,150,40);

        btnExport.setBounds(620,260,150,40);

        // TABLE
        scroll.setBounds(350,30,550,200);

        // ADD COMPONENT
        add(lblNama);
        add(lblLokasi);
        add(lblTanggal);
        add(lblHarga);
        add(lblKuota);

        add(txtNama);
        add(txtLokasi);
        add(txtTanggal);
        add(txtHarga);
        add(txtKuota);

        add(btnTambah);
        add(btnUpdate);
        add(btnDelete);
        add(btnPrint);
        add(btnExport);

        add(scroll);

        // TABLE MODEL
        model.addColumn("ID");
        model.addColumn("Nama Event");
        model.addColumn("Lokasi");
        model.addColumn("Tanggal");
        model.addColumn("Harga");
        model.addColumn("Kuota");

        tableEvent.setModel(model);

        // LOAD TABLE
        controller.loadTable(model);

        // CLICK TABLE
        tableEvent.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int row =
                        tableEvent.getSelectedRow();

                selectedId =
                        Integer.parseInt(
                                model.getValueAt(row,0)
                                .toString()
                        );

                txtNama.setText(
                        model.getValueAt(row,1)
                        .toString()
                );

                txtLokasi.setText(
                        model.getValueAt(row,2)
                        .toString()
                );

                txtTanggal.setText(
                        model.getValueAt(row,3)
                        .toString()
                );

                txtHarga.setText(
                        model.getValueAt(row,4)
                        .toString()
                );

                txtKuota.setText(
                        model.getValueAt(row,5)
                        .toString()
                );
            }
        });

        // TAMBAH
        btnTambah.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String nama =
                            txtNama.getText();

                    String lokasi =
                            txtLokasi.getText();

                    String tanggal =
                            txtTanggal.getText();

                    double harga =
                            Double.parseDouble(
                                    txtHarga.getText()
                            );

                    int kuota =
                            Integer.parseInt(
                                    txtKuota.getText()
                            );

                    controller.insertEvent(
                            nama,
                            lokasi,
                            tanggal,
                            harga,
                            kuota
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "Data Berhasil Ditambahkan"
                    );

                    refreshTable();

                    clearForm();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }
            }
        });

        // UPDATE
        btnUpdate.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String nama =
                            txtNama.getText();

                    String lokasi =
                            txtLokasi.getText();

                    String tanggal =
                            txtTanggal.getText();

                    double harga =
                            Double.parseDouble(
                                    txtHarga.getText()
                            );

                    int kuota =
                            Integer.parseInt(
                                    txtKuota.getText()
                            );

                    controller.updateEvent(
                            selectedId,
                            nama,
                            lokasi,
                            tanggal,
                            harga,
                            kuota
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "Data Berhasil Diupdate"
                    );

                    refreshTable();

                    clearForm();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }
            }
        });

        // DELETE
        btnDelete.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    controller.deleteEvent(selectedId);

                    JOptionPane.showMessageDialog(
                            null,
                            "Data Berhasil Dihapus"
                    );

                    refreshTable();

                    clearForm();

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }
            }
        });

        // PRINT REPORT
        btnPrint.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    boolean complete =
                            tableEvent.print();

                    if(complete) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Print Berhasil"
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Print Dibatalkan"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }
            }
        });

        // EXPORT TXT
        btnExport.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    FileWriter fw =
                            new FileWriter(
                                    "event_report.txt"
                            );

                    BufferedWriter bw =
                            new BufferedWriter(fw);

                    bw.write("=== DATA EVENT ===");

                    bw.newLine();
                    bw.newLine();

                    for(int i = 0;
                        i < model.getRowCount();
                        i++) {

                        bw.write(
                                "ID : "
                                + model.getValueAt(i,0)
                        );

                        bw.newLine();

                        bw.write(
                                "Nama : "
                                + model.getValueAt(i,1)
                        );

                        bw.newLine();

                        bw.write(
                                "Lokasi : "
                                + model.getValueAt(i,2)
                        );

                        bw.newLine();

                        bw.write(
                                "Tanggal : "
                                + model.getValueAt(i,3)
                        );

                        bw.newLine();

                        bw.write(
                                "Harga : "
                                + model.getValueAt(i,4)
                        );

                        bw.newLine();

                        bw.write(
                                "Kuota : "
                                + model.getValueAt(i,5)
                        );

                        bw.newLine();

                        bw.write(
                                "----------------------"
                        );

                        bw.newLine();
                    }

                    bw.close();

                    JOptionPane.showMessageDialog(
                            null,
                            "Export TXT Berhasil"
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

    // REFRESH TABLE
    public void refreshTable() {

        model.setRowCount(0);

        controller.loadTable(model);
    }

    // CLEAR FORM
    public void clearForm() {

        txtNama.setText("");
        txtLokasi.setText("");
        txtTanggal.setText("");
        txtHarga.setText("");
        txtKuota.setText("");

        selectedId = 0;
    }
}