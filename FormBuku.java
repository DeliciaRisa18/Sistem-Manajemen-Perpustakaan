import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FormBuku extends JFrame {

    BukuDAO dao = new BukuDAO();
    List<Buku> list;

    JTextField txtJudul = new JTextField();
    JTextField txtPenulis = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtCari = new JTextField();

    JTable table = new JTable();
    DefaultTableModel model;

    public FormBuku() {
        setTitle("Data Buku");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel l1 = new JLabel("Judul");
        JLabel l2 = new JLabel("Penulis");
        JLabel l3 = new JLabel("Harga");

        JButton btnSimpan = new JButton("Simpan");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnCari = new JButton("Cari");

        l1.setBounds(20, 20, 100, 25);
        l2.setBounds(20, 50, 100, 25);
        l3.setBounds(20, 80, 100, 25);

        txtJudul.setBounds(120, 20, 150, 25);
        txtPenulis.setBounds(120, 50, 150, 25);
        txtHarga.setBounds(120, 80, 150, 25);

        btnSimpan.setBounds(300, 20, 100, 25);
        btnEdit.setBounds(300, 50, 100, 25);
        btnHapus.setBounds(300, 80, 100, 25);

        txtCari.setBounds(20, 120, 150, 25);
        btnCari.setBounds(180, 120, 80, 25);

        model = new DefaultTableModel(new Object[]{"ID", "Judul", "Penulis", "Harga"}, 0);
        table.setModel(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 160, 540, 180);

        add(l1); add(l2); add(l3);
        add(txtJudul); add(txtPenulis); add(txtHarga);
        add(btnSimpan); add(btnEdit); add(btnHapus);
        add(txtCari); add(btnCari);
        add(sp);

        btnSimpan.addActionListener(e -> simpan());
        btnEdit.addActionListener(e -> edit());
        btnHapus.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());

        table.getSelectionModel().addListSelectionListener(e -> isiForm());

        loadData();
    }

    void loadData() {
        model.setRowCount(0);
        list = dao.getAll();
        for (Buku b : list) {
            model.addRow(new Object[]{
                    b.getId(), b.getJudul(), b.getPenulis(), b.getHarga()
            });
        }
    }

    void simpan() {
        Buku b = new Buku();
        b.setJudul(txtJudul.getText());
        b.setPenulis(txtPenulis.getText());
        b.setHarga(Double.parseDouble(txtHarga.getText()));
        dao.insert(b);
        loadData();
    }

    void edit() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Buku b = list.get(row);
        b.setJudul(txtJudul.getText());
        b.setPenulis(txtPenulis.getText());
        b.setHarga(Double.parseDouble(txtHarga.getText()));
        dao.update(b);
        loadData();
    }

    void hapus() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        dao.delete(list.get(row).getId());
        loadData();
    }

    void cari() {
        model.setRowCount(0);
        list = dao.search(txtCari.getText());
        for (Buku b : list) {
            model.addRow(new Object[]{
                    b.getId(), b.getJudul(), b.getPenulis(), b.getHarga()
            });
        }
    }

    void isiForm() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtJudul.setText(list.get(row).getJudul());
            txtPenulis.setText(list.get(row).getPenulis());
            txtHarga.setText(String.valueOf(list.get(row).getHarga()));
        }
    }

    public static void main(String[] args) {
        new FormBuku().setVisible(true);
    }
}