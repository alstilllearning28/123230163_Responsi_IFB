package View.Dosen;

import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ViewData extends JFrame {
    public JLabel lbTitle = new JLabel("Daftar Dosen", SwingConstants.LEFT);
    public JLabel lbCari = new JLabel("Cari:");
    public JTextField txtCari = new JTextField(20);
    public JButton btnCari = new JButton("Cari Data");
    
    public JTable tabel = new JTable();
    private JScrollPane scrollPane = new JScrollPane(tabel);
    
    public JButton btnTambah = new JButton("Tambah Dosen");
    public JButton btnEdit = new JButton("Edit Dosen");
    public JButton btnHapus = new JButton("Hapus Dosen");
    public JButton btnKembali = new JButton("Kembali");

    public ViewData() {
        setTitle("Dosen");
        setSize(700, 500);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(lbCari);
        searchPanel.add(txtCari);
        searchPanel.add(btnCari);
        
        lbTitle.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(lbTitle, BorderLayout.WEST);
        topPanel.add(searchPanel, BorderLayout.EAST);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));


        JPanel botPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botPanel.add(btnTambah);
        botPanel.add(btnEdit);
        botPanel.add(btnHapus);
        botPanel.add(btnKembali);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(botPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }
}
