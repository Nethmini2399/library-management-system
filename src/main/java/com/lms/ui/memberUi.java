package com.lms.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class memberUi extends JFrame {

    private JPanel jpane;
    private JTabbedPane tabbedPane1;
    private JButton logoutbtn;
    private JLabel titlee;

    public memberUi() {

        setTitle("Member");
        setSize(1200,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
        setContentPane(jpane);


        titlee.setFont(new Font("Segoe UI", Font.BOLD, 25));


        logoutbtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            int option = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure want to logout?",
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
