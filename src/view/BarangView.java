package view;

import model.Barang;
import view.tablemodel.BarangTableModel;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class BarangView extends JFrame {

    private JTable table;
    private JTextField txtSearch;
    private JButton btnAdd, btnEdit, btnDelete, btnRefresh;
    private BarangTableModel tableModel;

    public BarangView() {
        setTitle("📦 Management Barang");
        setSize(950, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
    }

    private void initUI() {
        // ==== SEARCH ====
        txtSearch = new JTextField(20);

        // ==== BUTTON ====
        btnAdd = new JButton("➕ Add");
        btnEdit = new JButton("✏ Edit");
        btnDelete = new JButton("🗑 Delete");
        btnRefresh = new JButton("🔄 Refresh");

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topPanel.add(new JLabel("🔍 Search: "), BorderLayout.WEST);
        topPanel.add(txtSearch, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnRefresh);

        topPanel.add(btnPanel, BorderLayout.EAST);

        // ==== TABLE ====
        tableModel = new BarangTableModel(List.of());
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    // ================= CONTROLLER ACCESS =================
    public void setTableData(List<Barang> data) {
        tableModel.setData(data);
    }

    public JTextField getTxtSearch() { return txtSearch; }
    public JButton getBtnAdd() { return btnAdd; }
    public JButton getBtnEdit() { return btnEdit; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnRefresh() { return btnRefresh; }

    public int getSelectedRow() {
        return table.getSelectedRow();
    }

    public int getSelectedBarangId() {
        return (int) table.getValueAt(getSelectedRow(), 0);
    }

    public Barang getSelectedBarang() {
        int row = getSelectedRow();
        return new Barang(
                (int) table.getValueAt(row, 0),
                table.getValueAt(row, 1).toString(),
                table.getValueAt(row, 2).toString(),
                table.getValueAt(row, 3).toString(),
                (int) table.getValueAt(row, 4),
                (double) table.getValueAt(row, 5)
        );
    }
}
