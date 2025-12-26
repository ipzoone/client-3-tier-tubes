package view.tablemodel;

import model.Barang;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class BarangTableModel extends AbstractTableModel {

    private final String[] columnNames = {
            "ID", "Kode Barang", "Nama Barang", "Kategori", "Stok", "Harga"
    };

    private List<Barang> data;

    public BarangTableModel(List<Barang> data) {
        this.data = data;
    }

    public void setData(List<Barang> data) {
        this.data = data;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return data == null ? 0 : data.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = data.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> b.getId();
            case 1 -> b.getKodeBarang();
            case 2 -> b.getNamaBarang();
            case 3 -> b.getKategori();
            case 4 -> b.getStok();
            case 5 -> b.getHarga();
            default -> null;
        };
    }
}
