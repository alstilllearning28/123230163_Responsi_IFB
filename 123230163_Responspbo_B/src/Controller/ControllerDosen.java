package Controller;

import Model.Dosen.*;
import View.Dosen.ViewData;
import View.Menu.MenuView;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerDosen {
    ViewData view;
    InterfaceDAODosen implementDAO;
    List<ModelDosen> list;

    public ControllerDosen(ViewData view) {
        this.view = view;
        this.implementDAO = (InterfaceDAODosen) new DAODosen();
   
        isiTabel();
        this.view.btnCari.addActionListener(e -> {
            cariData();
        });

        this.view.btnKembali.addActionListener(e -> {
            new MenuView("admin").setVisible(true); 
            view.dispose();
        });
        this.view.btnHapus.addActionListener(e -> {
            hapusData();
        });
    }

    public final void isiTabel() {
        list = implementDAO.getAll();
        ModelTableDosen mt = new ModelTableDosen(list);
        view.tabel.setModel(mt);
    }

    public void cariData() {
        String keyword = view.txtCari.getText(); 
        if (keyword.isEmpty()) {
            isiTabel();
        } else {
            list = implementDAO.search(keyword); 
            view.tabel.setModel(new ModelTableDosen(list));
        }
    }

    public void hapusData() {
        int row = view.tabel.getSelectedRow();
        if (row != -1) {
            int id = (int) view.tabel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                implementDAO.delete(id);
                isiTabel();
            }
        } else {
            JOptionPane.showMessageDialog(view, "Pilih data yang ingin dihapus!");
        }
    }
}