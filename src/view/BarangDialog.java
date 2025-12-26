package view;

import model.Barang;

import javax.swing.*;
import java.awt.*;

public class BarangDialog extends JDialog {

    private JTextField txtKode, txtNama, txtKategori, txtStok, txtHarga;
    private Barang barang;
    private boolean confirmed = false;

    // ===== ADD =====
    public BarangDialog(JFrame parent) {
        super(parent, "Tambah Barang", true);
        initUI();
    }

    // ===== EDIT =====
    public BarangDialog(JFrame parent, Barang barang) {
        super(parent, "Edit Barang", true);
        initUI();
        fillForm(barang);
        this.barang = barang;
    }

    private void initUI() {
        setSize(420, 300);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        form.add(new JLabel("Kode Barang"));
        txtKode = new JTextField();
        form.add(txtKode);

        form.add(new JLabel("Nama Barang"));
        txtNama = new JTextField();
        form.add(txtNama);

        form.add(new JLabel("Kategori"));
        txtKategori = new JTextField();
        form.add(txtKategori);

        form.add(new JLabel("Stok"));
        txtStok = new JTextField();
        form.add(txtStok);

        form.add(new JLabel("Harga"));
        txtHarga = new JTextField();
        form.add(txtHarga);

        JButton btnSave = new JButton("💾 Simpan");
        JButton btnCancel = new JButton("❌ Batal");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);

        btnSave.addActionListener(e -> {
            barang = new Barang(
                    barang == null ? 0 : barang.getId(),
                    txtKode.getText(),
                    txtNama.getText(),
                    txtKategori.getText(),
                    Integer.parseInt(txtStok.getText()),
                    Double.parseDouble(txtHarga.getText())
            );
            confirmed = true;
            dispose();
        });

        btnCancel.addActionListener(e -> dispose());

        add(form, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void fillForm(Barang b) {
        txtKode.setText(b.getKodeBarang());
        txtNama.setText(b.getNamaBarang());
        txtKategori.setText(b.getKategori());
        txtStok.setText(String.valueOf(b.getStok()));
        txtHarga.setText(String.valueOf(b.getHarga()));
    }

    public Barang getBarang() {
        return confirmed ? barang : null;
    }
}
