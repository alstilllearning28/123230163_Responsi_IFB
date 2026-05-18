package View.Menu;

import Controller.ControllerMahasiswa;
import Controller.ControllerDosen;
import View.Login.LoginView;
import Model.User.DAOUser;
import Controller.ControllerLogin;
import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {
    private JLabel lbWelcome = new JLabel();
    private JButton btnMahasiswa = new JButton("Mahasiswa");
    private JButton btnDosen = new JButton("Dosen");
    private JButton btnLogout = new JButton("Logout");

    public MenuView(String username) {
        setTitle("Menu Utama");
        setSize(400, 350);
        setLayout(new GridLayout(5, 1, 10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        lbWelcome.setText("Selamat Datang, " + username + "!");
        lbWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        lbWelcome.setHorizontalAlignment(SwingConstants.CENTER);

        add(lbWelcome);
        add(new JLabel("Silahkan Pilih menu :", SwingConstants.CENTER));
        add(btnMahasiswa);
        add(btnDosen);
        add(btnLogout);

        btnMahasiswa.addActionListener(e -> {
            View.Mahasiswa.ViewData vd = new View.Mahasiswa.ViewData();
            new ControllerMahasiswa(vd);
            vd.setVisible(true);
            this.dispose();
        });

        btnDosen.addActionListener(e -> {
            View.Dosen.ViewData vs = new View.Dosen.ViewData();
            new ControllerDosen(vs);
            vs.setVisible(true);
            this.dispose();
        });

        btnLogout.addActionListener(e -> {
            LoginView lv = new LoginView();
            new ControllerLogin(lv, new DAOUser());
            lv.setVisible(true);
            this.dispose();
        });

        setLocationRelativeTo(null);
    }
}