package worker;

import controller.BarangController;
import view.BarangView;

import javax.swing.*;

public class GudangCoreApp {

    public static void main(String[] args) {

        // Set Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            BarangView view = new BarangView();
            new BarangController(view); // controller dihubungkan ke view
            view.setLocationRelativeTo(null);
            view.setVisible(true);
        });
    }
}
