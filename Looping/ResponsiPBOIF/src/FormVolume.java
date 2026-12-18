
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author RAHMAT
 */
public class FormVolume extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormVolume.class.getName());

    /**
     * Creates new form FormVolume
     */
    public FormVolume() {
      setTitle("Aplikasi Hitung Volume Bangun Ruang");
        setSize(450, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Mengubah warna background GUI (Sesuai instruksi spesifikasi no. 7)
        Color customBg = new Color(225, 235, 245); // Warna soft blue/slate
        getContentPane().setBackground(customBg);

        // Judul Form
        JLabel lblTitle = new JLabel("Aplikasi Hitung Volume Bangun Ruang", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblTitle.setBounds(20, 15, 400, 25);
        add(lblTitle);

        // Label & ComboBox Bangun Ruang
        JLabel lblBangun = new JLabel("Bangun Ruang");
        lblBangun.setBounds(40, 55, 100, 25);
        add(lblBangun);

        cbBangunRuang = new JComboBox<>(new String[]{"Kubus", "Balok"});
        cbBangunRuang.setBounds(220, 55, 150, 25);
        add(cbBangunRuang);

        // --- Section Kubus ---
        lblHeaderKubus = new JLabel("<<Jika Kubus Dipilih>>");
        lblHeaderKubus.setBounds(40, 90, 200, 20);
        add(lblHeaderKubus);

        lblSisi = new JLabel("Sisi");
        lblSisi.setBounds(40, 115, 80, 25);
        add(lblSisi);

        txtSisi = new JTextField();
        txtSisi.setBounds(130, 115, 70, 25);
        add(txtSisi);

        // --- Section Balok ---
        lblHeaderBalok = new JLabel("<<Jika Balok Dipilih>>");
        lblHeaderBalok.setBounds(40, 150, 200, 20);
        add(lblHeaderBalok);

        lblPanjang = new JLabel("Panjang");
        lblPanjang.setBounds(40, 175, 60, 25);
        add(lblPanjang);

        txtPanjang = new JTextField();
        txtPanjang.setBounds(95, 175, 50, 25);
        add(txtPanjang);

        lblLebar = new JLabel("Lebar");
        lblLebar.setBounds(155, 175, 45, 25);
        add(lblLebar);

        txtLebar = new JTextField();
        txtLebar.setBounds(200, 175, 50, 25);
        add(txtLebar);

        lblTinggi = new JLabel("Tinggi");
        lblTinggi.setBounds(260, 175, 45, 25);
        add(lblTinggi);

        txtTinggi = new JTextField();
        txtTinggi.setBounds(305, 175, 50, 25);
        add(txtTinggi);

        // --- Button Hitung & Reset ---
        btnHitung = new JButton("Hitung Volume");
        btnHitung.setBounds(40, 220, 150, 30);
        add(btnHitung);

        btnReset = new JButton("Reset");
        btnReset.setBounds(205, 220, 100, 30);
        add(btnReset);

        // --- Output Text Area ---
        txtHasil = new JTextArea();
        txtHasil.setEditable(false);
        txtHasil.setBounds(40, 270, 350, 160);
        txtHasil.setBorder(BorderFactory.createEtchedBorder());
        add(txtHasil);

        // Listener ComboBox untuk enable/disable input sesuai pilihan
        cbBangunRuang.addActionListener(e -> updateFormState());

        // Listener Button Hitung
        btnHitung.addActionListener(e -> hitung());

        // Listener Button Reset
        btnReset.addActionListener(e -> resetForm());

        // Inisialisasi tampilan awal
        updateFormState();
    }
    
private void updateFormState() {
    boolean isKubus = cbBangunRuang.getSelectedItem().equals("Kubus");

    // --- LOGIKA KUBUS ---
    // Jika Kubus dipilih: tampilkan komponen Kubus, sembunyikan Balok
    lblHeaderKubus.setVisible(isKubus);
    lblSisi.setVisible(isKubus);
    txtSisi.setVisible(isKubus);
    if (!isKubus) txtSisi.setText(""); // Reset isi jika disembunyikan

    // --- LOGIKA BALOK ---
    // Jika Balok dipilih: tampilkan komponen Balok, sembunyikan Kubus
    lblHeaderBalok.setVisible(!isKubus);
    lblPanjang.setVisible(!isKubus);
    txtPanjang.setVisible(!isKubus);
    lblLebar.setVisible(!isKubus);
    txtLebar.setVisible(!isKubus);
    lblTinggi.setVisible(!isKubus);
    txtTinggi.setVisible(!isKubus);
    
    if (isKubus) {
        txtPanjang.setText("");
        txtLebar.setText("");
        txtTinggi.setText("");
    }
}
    private void hitung() {
        String pilihan = (String) cbBangunRuang.getSelectedItem();
        txtHasil.setText("");

        try {
            if (pilihan.equals("Kubus")) {
                // Validasi field kosong
                if (txtSisi.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Field Sisi tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double sisi = Double.parseDouble(txtSisi.getText());
                
                // Menerapkan Polymorphism
                Bangunruang kubus = new Kubus(sisi);
                txtHasil.setText("Hasil Volume: " + kubus.hitungVolume());

            } else if (pilihan.equals("Balok")) {
                // Validasi field kosong
                if (txtPanjang.getText().trim().isEmpty() || 
                    txtLebar.getText().trim().isEmpty() || 
                    txtTinggi.getText().trim().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(this, "Field Panjang, Lebar, dan Tinggi tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double p = Double.parseDouble(txtPanjang.getText());
                double l = Double.parseDouble(txtLebar.getText());
                double t = Double.parseDouble(txtTinggi.getText());

                // Menerapkan Polymorphism
                Bangunruang balok = new Balok(p, l, t);
                txtHasil.setText("Hasil Volume: " + balok.hitungVolume());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan angka yang valid!", "Error Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void resetForm() {
        txtSisi.setText("");
        txtPanjang.setText("");
        txtLebar.setText("");
        txtTinggi.setText("");
        txtHasil.setText("");
        cbBangunRuang.setSelectedIndex(0);
        updateFormState();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbBangunRuang = new javax.swing.JComboBox<>();
        txtSisi = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        lblSisi = new javax.swing.JLabel();
        txtPanjang = new javax.swing.JTextField();
        lblPanjang = new javax.swing.JLabel();
        txtLebar = new javax.swing.JTextField();
        lblLebar = new javax.swing.JLabel();
        txtTinggi = new javax.swing.JTextField();
        lblTinggi = new javax.swing.JLabel();
        btnHitung = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtHasil = new javax.swing.JTextArea();
        btnReset = new javax.swing.JButton();
        lblHeaderKubus = new javax.swing.JLabel();
        lblHeaderBalok = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbBangunRuang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel1.setText("Bangun Ruang");

        lblSisi.setText("Sisi");

        lblPanjang.setText("Panjang");

        lblLebar.setText("Lebar");

        lblTinggi.setText("Tinggi");

        btnHitung.setText("Hitung Volume");

        txtHasil.setColumns(20);
        txtHasil.setRows(5);
        jScrollPane1.setViewportView(txtHasil);

        btnReset.setText("Reset");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblHeaderKubus, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbBangunRuang, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(83, 83, 83))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnHitung)
                                .addGap(18, 18, 18)
                                .addComponent(btnReset))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblPanjang, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblSisi, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtSisi, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtPanjang, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(lblLebar, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtLebar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(116, 116, 116)
                                        .addComponent(lblTinggi, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtTinggi, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addContainerGap(53, Short.MAX_VALUE))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(45, 45, 45)
                    .addComponent(lblHeaderBalok, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(478, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbBangunRuang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSisi))
                .addGap(28, 28, 28)
                .addComponent(lblHeaderKubus)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPanjang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPanjang)
                    .addComponent(txtLebar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLebar)
                    .addComponent(txtTinggi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTinggi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung)
                    .addComponent(btnReset))
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(124, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(121, 121, 121)
                    .addComponent(lblHeaderBalok)
                    .addContainerGap(315, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormVolume().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> cbBangunRuang;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHeaderBalok;
    private javax.swing.JLabel lblHeaderKubus;
    private javax.swing.JLabel lblLebar;
    private javax.swing.JLabel lblPanjang;
    private javax.swing.JLabel lblSisi;
    private javax.swing.JLabel lblTinggi;
    private javax.swing.JTextArea txtHasil;
    private javax.swing.JTextField txtLebar;
    private javax.swing.JTextField txtPanjang;
    private javax.swing.JTextField txtSisi;
    private javax.swing.JTextField txtTinggi;
    // End of variables declaration//GEN-END:variables
}
