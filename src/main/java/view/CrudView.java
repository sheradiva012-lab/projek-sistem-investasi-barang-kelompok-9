package view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class CrudView extends JPanel {

    public final JTextField[] fields;

    public final JButton simpan = new JButton("Simpan");
    public final JButton ubah = new JButton("Ubah");
    public final JButton hapus = new JButton("Hapus");
    public final JButton reset = new JButton("Reset");

    public final JTable table;
    public final DefaultTableModel data;

    public final JComboBox<model.KategoriModel> kategori =
            new JComboBox<>();

    public CrudView(String[] labels, String[] columns, int combo) {
        super(new BorderLayout(8, 8));

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        fields = new JTextField[labels.length];

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));

        for (int i = 0; i < labels.length; i++) {
            form.add(new JLabel(labels[i]));
            fields[i] = new JTextField();
            form.add(i == combo ? kategori : fields[i]);
        }

        JPanel buttons = new JPanel();

        for (JButton b : new JButton[]{simpan, ubah, hapus, reset}) {
            buttons.add(b);
        }

        JPanel top = new JPanel(new BorderLayout());

        top.add(form);
        top.add(buttons, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        data = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(data);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table));

        clear();
    }

    public void clear() {
        table.clearSelection();

        for (JTextField f : fields) {
            f.setText("");
        }

        fields[0].setEditable(true);
        simpan.setEnabled(true);
        ubah.setEnabled(false);
        hapus.setEnabled(false);
    }

    public void selected() {
        fields[0].setEditable(false);
        simpan.setEnabled(false);
        ubah.setEnabled(true);
        hapus.setEnabled(true);
    }

    public void error(Exception e) {
        JOptionPane.showMessageDialog(
            this,
            e.getMessage(),
            "Kesalahan",
            JOptionPane.ERROR_MESSAGE
        );
    }
}