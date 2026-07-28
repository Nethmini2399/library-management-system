package com.lms.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class librarianUi extends JFrame {

    private JPanel jpane;
    private JButton logoutbtn;
    private JTabbedPane tabbedPane1;
    private JTabbedPane tabbedPane2;
    private JLabel topic;

    public librarianUi() {

        setTitle("Librarian");
        setSize(1200,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
        setContentPane(jpane);

        topic.setFont(new Font("Segoe UI", Font.BOLD, 25));


        logoutbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int option = JOptionPane.showConfirmDialog(
                        null,
                        "Are you Sure want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION
                );

                if (option == JOptionPane.YES_OPTION) {

                    new loginUi().setVisible(true);
                    dispose();
                }
            }
        });
    }
}
