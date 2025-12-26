package controller;

import api.BarangApiClient;
import model.Barang;
import view.BarangDialog;
import view.BarangView;

import javax.swing.*;
import java.util.List;

public class BarangController {

    private final BarangView view;
    private final BarangApiClient api;

    public BarangController(BarangView view) {
        this.view = view;
        this.api = new BarangApiClient();

        initController();
        loadData();
    }

    // ================= INIT =================
    private void initController() {
        view.getBtnRefresh().addActionListener(e -> loadData());
        view.getBtnAdd().addActionListener(e -> tambahBarang());
        view.getBtnEdit().addActionListener(e -> editBarang());
        view.getBtnDelete().addActionListener(e -> hapusBarang());

        view.getTxtSearch().addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                cariBarang(view.getTxtSearch().getText());
            }
        });
    }

    // ================= LOAD =================
    private void loadData() {
        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() {
                return api.getAllBarang();
            }

            @Override
            protected void done() {
                try {
                    view.setTableData(get());
                } catch (Exception e) {
                    showError(e.getMessage());
                }
            }
        }.execute();
    }

    // ================= TAMBAH =================
    private void tambahBarang() {
        BarangDialog dialog = new BarangDialog(view);
        dialog.setVisible(true);

        Barang barang = dialog.getBarang();
        if (barang == null) return;

        if (api.createBarang(barang)) {
            loadData();
            showInfo("Barang berhasil ditambahkan");
        }
    }

    // ================= EDIT =================
    private void editBarang() {
        int row = view.getSelectedRow();
        if (row < 0) {
            showWarning("Pilih data yang ingin diedit");
            return;
        }

        Barang selected = view.getSelectedBarang();
        BarangDialog dialog = new BarangDialog(view, selected);
        dialog.setVisible(true);

        Barang updated = dialog.getBarang();
        if (updated == null) return;

        if (api.updateBarang(updated)) {
            loadData();
            showInfo("Barang berhasil diperbarui");
        }
    }

    // ================= HAPUS =================
    private void hapusBarang() {
        int row = view.getSelectedRow();
        if (row < 0) {
            showWarning("Pilih data barang terlebih dahulu");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus barang ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        int id = view.getSelectedBarangId();

        if (api.deleteBarang(id)) {
            loadData();
            showInfo("Barang berhasil dihapus");
        }
    }

    // ================= SEARCH =================
    private void cariBarang(String keyword) {
        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() {
                return api.searchBarang(keyword);
            }

            @Override
            protected void done() {
                try {
                    view.setTableData(get());
                } catch (Exception e) {
                    showError(e.getMessage());
                }
            }
        }.execute();
    }

    // ================= UTIL =================
    private void showError(String msg) {
        JOptionPane.showMessageDialog(view, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(view, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showWarning(String msg) {
        JOptionPane.showMessageDialog(view, msg, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }
}
