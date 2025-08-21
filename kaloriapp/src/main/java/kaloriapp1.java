/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author ALFIYAH FEBRIANTI
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class kaloriapp1 extends javax.swing.JFrame {

    // Method to add food data
    private void addFood(String namaMakanan, int jumlahGram, int kaloriPerGram) {
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "INSERT INTO makanan (nama, jumlah_gram, kalori_per_gram) VALUES (?, ?, ?)";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    stmt.setString(1, namaMakanan);
	    stmt.setInt(2, jumlahGram);
	    stmt.setInt(3, kaloriPerGram);
	    stmt.executeUpdate();
	    JOptionPane.showMessageDialog(this, "Data makanan berhasil ditambahkan");
	    loadFoodData();
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menambahkan data");
	}
    }

    // Method to edit food data
    private void editFood(int id, String namaMakanan, int jumlahGram, int kaloriPerGram) {
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "UPDATE makanan SET nama = ?, jumlah_gram = ?, kalori_per_gram = ? WHERE id = ?";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    stmt.setString(1, namaMakanan);
	    stmt.setInt(2, jumlahGram);
	    stmt.setInt(3, kaloriPerGram);
	    stmt.setInt(4, id);
	    stmt.executeUpdate();
	    JOptionPane.showMessageDialog(this, "Data makanan berhasil diubah");
	    loadFoodData();
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mengubah data");
	}
    }

    // Method to delete food data
    private void deleteFood(int id) {
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "DELETE FROM makanan WHERE id = ?";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    stmt.setInt(1, id);
	    stmt.executeUpdate();
	    JOptionPane.showMessageDialog(this, "Data makanan berhasil dihapus");
	    loadFoodData();
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menghapus data");
	}
    }

    // Method to load food data into the table
    private void loadFoodData() {
	DefaultTableModel model = (DefaultTableModel) tabelMakanan.getModel();
	model.setRowCount(0); // Clear existing data
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "SELECT * FROM makanan";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    ResultSet rs = stmt.executeQuery();
	    while (rs.next()) {
		Object[] row = {
		    rs.getInt("id"),
		    rs.getString("nama"),
		    rs.getInt("jumlah_gram"),
		    rs.getInt("kalori_per_gram")
		};
		model.addRow(row);
	    }
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat memuat data makanan. Periksa koneksi anda!");
	}
    }

    // Method to load food data into the table
    private void loadActivityData() {
	DefaultTableModel model = (DefaultTableModel) tabelAktivitas.getModel();
	model.setRowCount(0); // Clear existing data
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "SELECT * FROM aktivitas";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    ResultSet rs = stmt.executeQuery();
	    while (rs.next()) {
		Object[] row = {
		    rs.getInt("id"),
		    rs.getString("nama_aktivitas"),
		    rs.getInt("durasi_menit"),
		    rs.getInt("kalori_terbakar_per_menit")
		};
		model.addRow(row);
	    }
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat memuat data aktivitas. Periksa koneksi anda!");
	}
    }
    
    // Method to add food data
    private void addActivity(String namaAktivitas, int durasiMenit, int kaloriTerbakarPerMenit) {
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "INSERT INTO aktivitas (nama_aktivitas, durasi_menit, kalori_terbakar_per_menit) VALUES (?, ?, ?)";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    stmt.setString(1, namaAktivitas);
	    stmt.setInt(2, durasiMenit);
	    stmt.setInt(3, kaloriTerbakarPerMenit);
	    stmt.executeUpdate();
	    JOptionPane.showMessageDialog(this, "Data aktivitas berhasil ditambahkan");
	    loadActivityData();
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menambahkan data");
	}
    }

    // Method to edit food data
    private void editActivity(int id, String namaAktivitas, int durasiMenit, int kaloriTerbakarPerMenit) {
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "UPDATE aktivitas SET nama_aktivitas = ?, durasi_menit = ?, kalori_terbakar_per_menit = ? WHERE id = ?";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    stmt.setString(1, namaAktivitas);
	    stmt.setInt(2, durasiMenit);
	    stmt.setInt(3, kaloriTerbakarPerMenit);
	    stmt.setInt(4, id);
	    stmt.executeUpdate();
	    JOptionPane.showMessageDialog(this, "Data aktivitas berhasil diubah");
	    loadActivityData();
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mengubah data");
	}
    }

    // Method to delete food data
    private void deleteActivity(int id) {
	try (Connection conn = DatabaseConnection.getConnection()) {
	    String query = "DELETE FROM aktivitas WHERE id = ?";
	    PreparedStatement stmt = conn.prepareStatement(query);
	    stmt.setInt(1, id);
	    stmt.executeUpdate();
	    JOptionPane.showMessageDialog(this, "Data aktivitas berhasil dihapus");
	    loadActivityData();
	} catch (SQLException e) {
	    e.printStackTrace();
	    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menghapus data");
	}
    }

    /**
     * Creates new form kaloriapp1
     */
    public kaloriapp1() {
        initComponents();
	tabelMakanan.setModel(new DefaultTableModel(
	    new Object[][]{},
	    new String[]{"ID", "Nama Makanan", "Jumlah Gram", "Kalori Per Gram"}
	));
	tabelAktivitas.setModel(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Nama Aktivitas", "Durasi (Menit)", "Kalori Terbakar/Menit"}
        ));
	loadFoodData(); // Load data when the application starts
	loadActivityData();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        namaMakanan = new javax.swing.JTextField();
        jumlahGram = new javax.swing.JTextField();
        kaloriPerGram = new javax.swing.JTextField();
        btnHapusAktivitas = new javax.swing.JButton();
        btnTambahAktivitas = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        namaAktivitas = new javax.swing.JTextField();
        durasiMenit = new javax.swing.JTextField();
        kaloriTerbakarPerMenit = new javax.swing.JTextField();
        btnTambahMakanan = new javax.swing.JButton();
        btnHapusMakanan = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        totalKaloriTerbakar = new javax.swing.JTextField();
        totalKonsumsiKalori = new javax.swing.JTextField();
        totalKaloriHarian = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelMakanan = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelAktivitas = new javax.swing.JTable();
        btnHitungKalori = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        btnEditMakanan = new javax.swing.JButton();
        btnEditAktivitas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Daily Calorie Routine");

        jPanel1.setBackground(new java.awt.Color(0, 204, 51));
        jPanel1.setName(""); // NOI18N

        jLabel1.setFont(new java.awt.Font("Snap ITC", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 255));
        jLabel1.setText("DAILY CALORIE TRACKER");

        jLabel2.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(153, 51, 0));
        jLabel2.setText("NAMA MAKANAN");

        jLabel3.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 51, 0));
        jLabel3.setText("JUMLAH gram/porsi");

        jLabel4.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(153, 51, 0));
        jLabel4.setText("KALORI per gram/porsi");

        namaMakanan.setBackground(new java.awt.Color(255, 204, 255));

        jumlahGram.setBackground(new java.awt.Color(255, 204, 255));

        kaloriPerGram.setBackground(new java.awt.Color(255, 204, 255));
        kaloriPerGram.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kaloriPerGramActionPerformed(evt);
            }
        });

        btnHapusAktivitas.setBackground(new java.awt.Color(255, 255, 0));
        btnHapusAktivitas.setFont(new java.awt.Font("Tempus Sans ITC", 1, 12)); // NOI18N
        btnHapusAktivitas.setForeground(new java.awt.Color(51, 51, 51));
        btnHapusAktivitas.setText("Hapus aktivitas");
        btnHapusAktivitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusAktivitasActionPerformed(evt);
            }
        });

        btnTambahAktivitas.setBackground(new java.awt.Color(255, 255, 0));
        btnTambahAktivitas.setFont(new java.awt.Font("Tempus Sans ITC", 1, 12)); // NOI18N
        btnTambahAktivitas.setText("Tambah aktivitas");
        btnTambahAktivitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahAktivitasActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 51, 0));
        jLabel5.setText("NAMA AKTIVITAS");

        jLabel6.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 51, 0));
        jLabel6.setText("DURASI (MENIT)");

        jLabel7.setFont(new java.awt.Font("Yu Gothic UI Semilight", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 51, 0));
        jLabel7.setText("KALORI TERBAKAR ");

        namaAktivitas.setBackground(new java.awt.Color(255, 204, 255));

        durasiMenit.setBackground(new java.awt.Color(255, 204, 255));

        kaloriTerbakarPerMenit.setBackground(new java.awt.Color(255, 204, 255));

        btnTambahMakanan.setBackground(new java.awt.Color(255, 255, 0));
        btnTambahMakanan.setFont(new java.awt.Font("Tempus Sans ITC", 1, 12)); // NOI18N
        btnTambahMakanan.setText("Tambah makanan");
        btnTambahMakanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahMakananActionPerformed(evt);
            }
        });

        btnHapusMakanan.setBackground(new java.awt.Color(255, 255, 0));
        btnHapusMakanan.setFont(new java.awt.Font("Tempus Sans ITC", 1, 12)); // NOI18N
        btnHapusMakanan.setForeground(new java.awt.Color(51, 51, 51));
        btnHapusMakanan.setText("Hapus makanan");
        btnHapusMakanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusMakananActionPerformed(evt);
            }
        });

        jLabel8.setText("TOTAL KALORI YAG DIKONSUMSI");

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("TOTAL KALORI YANG TERBAKAR");

        jLabel10.setText("TOTAL KALORI HARIAN");

        totalKaloriTerbakar.setBackground(new java.awt.Color(255, 153, 51));
        totalKaloriTerbakar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalKaloriTerbakarActionPerformed(evt);
            }
        });

        totalKonsumsiKalori.setBackground(new java.awt.Color(255, 153, 51));
        totalKonsumsiKalori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalKonsumsiKaloriActionPerformed(evt);
            }
        });

        totalKaloriHarian.setBackground(new java.awt.Color(255, 153, 51));
        totalKaloriHarian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalKaloriHarianActionPerformed(evt);
            }
        });

        tabelMakanan.setBackground(new java.awt.Color(255, 222, 101));
        tabelMakanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tabelMakanan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelMakananMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelMakanan);

        tabelAktivitas.setBackground(new java.awt.Color(255, 222, 101));
        tabelAktivitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelAktivitas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelAktivitasMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabelAktivitas);

        btnHitungKalori.setText("HITUNG TOTAL KALORI");
        btnHitungKalori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungKaloriActionPerformed(evt);
            }
        });

        btnReset.setText("RESET");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnEditMakanan.setBackground(new java.awt.Color(255, 255, 0));
        btnEditMakanan.setFont(new java.awt.Font("Tempus Sans ITC", 1, 12)); // NOI18N
        btnEditMakanan.setForeground(new java.awt.Color(51, 51, 51));
        btnEditMakanan.setText("Ubah makanan");
        btnEditMakanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditMakananActionPerformed(evt);
            }
        });

        btnEditAktivitas.setBackground(new java.awt.Color(255, 255, 0));
        btnEditAktivitas.setFont(new java.awt.Font("Tempus Sans ITC", 1, 12)); // NOI18N
        btnEditAktivitas.setForeground(new java.awt.Color(51, 51, 51));
        btnEditAktivitas.setText("Ubah aktivitas");
        btnEditAktivitas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditAktivitasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 1025, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(btnHitungKalori, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(totalKaloriTerbakar, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGroup(jPanel1Layout.createSequentialGroup()
                                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addGap(16, 16, 16)))
                                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                            .addGap(12, 12, 12)
                                                            .addComponent(totalKonsumsiKalori, javax.swing.GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE))
                                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                            .addComponent(totalKaloriHarian)))))
                                            .addGap(6, 6, 6)
                                            .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(btnTambahAktivitas)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnHapusAktivitas)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnEditAktivitas))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(19, 19, 19))
                                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(6, 6, 6)
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addComponent(durasiMenit, javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(kaloriTerbakarPerMenit, javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(namaAktivitas, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 568, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(208, 208, 208)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 568, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(kaloriPerGram)
                                            .addComponent(jumlahGram)
                                            .addComponent(namaMakanan, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(37, 37, 37)
                                        .addComponent(btnTambahMakanan)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnHapusMakanan)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnEditMakanan)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 567, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(namaMakanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jumlahGram, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(kaloriPerGram, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTambahMakanan)
                            .addComponent(btnHapusMakanan)
                            .addComponent(btnEditMakanan))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(5, 5, 5)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(namaAktivitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(durasiMenit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(kaloriTerbakarPerMenit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel7)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnHapusAktivitas)
                            .addComponent(btnTambahAktivitas)
                            .addComponent(btnEditAktivitas))
                        .addGap(43, 43, 43)))
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(totalKaloriTerbakar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(totalKonsumsiKalori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(totalKaloriHarian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnReset))
                        .addGap(31, 31, 31))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnHitungKalori)
                        .addGap(93, 93, 93))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kaloriPerGramActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kaloriPerGramActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_kaloriPerGramActionPerformed

    private void btnTambahMakananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahMakananActionPerformed
        // TODO add your handling code here:
	String nama = namaMakanan.getText();
	int jumlah = Integer.parseInt(jumlahGram.getText());
	int kalori = Integer.parseInt(kaloriPerGram.getText());
	addFood(nama, jumlah, kalori);
	loadFoodData();
    }//GEN-LAST:event_btnTambahMakananActionPerformed

    private void btnHapusMakananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusMakananActionPerformed
        // TODO add your handling code here:
	int selectedRow = tabelMakanan.getSelectedRow();
	if (selectedRow != -1) {
	    
	    int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data ini?", 
		"Konfirmasi Hapus Data Makanan", JOptionPane.YES_NO_OPTION);
	    
	    if (confirm == JOptionPane.YES_NO_OPTION) {
		int id = (int) tabelMakanan.getValueAt(selectedRow, 0);
		deleteFood(id);
		loadFoodData();
	    }
	} else {
	    JOptionPane.showMessageDialog(kaloriapp1.this, "Pilih data yang akan dihapus");
	}
    }//GEN-LAST:event_btnHapusMakananActionPerformed

    private void tabelMakananMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelMakananMouseClicked
        // TODO add your handling code here:
	int selectedRow = tabelMakanan.getSelectedRow();
	namaMakanan.setText(tabelMakanan.getValueAt(selectedRow, 1).toString());
	jumlahGram.setText(tabelMakanan.getValueAt(selectedRow, 2).toString());
	kaloriPerGram.setText(tabelMakanan.getValueAt(selectedRow, 3).toString());
    }//GEN-LAST:event_tabelMakananMouseClicked

    private void btnEditMakananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditMakananActionPerformed
        // TODO add your handling code here:
	int selectedRow = tabelMakanan.getSelectedRow();
	if (selectedRow != -1) {
	    String nama = namaMakanan.getText();
	    int gram = Integer.parseInt(jumlahGram.getText());
	    int kalori = Integer.parseInt(kaloriPerGram.getText());
	    int id = Integer.parseInt(tabelMakanan.getValueAt(selectedRow, 0).toString()); // Assuming the first column is the ID

	    editFood(id,nama,gram,kalori);
	}
	loadFoodData();
    }//GEN-LAST:event_btnEditMakananActionPerformed

    private void tabelAktivitasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelAktivitasMouseClicked
        // TODO add your handling code here:
	int selectedRow = tabelAktivitas.getSelectedRow();
	namaAktivitas.setText(tabelAktivitas.getValueAt(selectedRow, 1).toString());
	durasiMenit.setText(tabelAktivitas.getValueAt(selectedRow, 2).toString());
	kaloriTerbakarPerMenit.setText(tabelAktivitas.getValueAt(selectedRow, 3).toString());
    }//GEN-LAST:event_tabelAktivitasMouseClicked

    private void btnTambahAktivitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahAktivitasActionPerformed
        // TODO add your handling code here:
	String nama = namaAktivitas.getText();
	int durasi = Integer.parseInt(durasiMenit.getText());
	int kalori = Integer.parseInt(kaloriTerbakarPerMenit.getText());
	addActivity(nama, durasi, kalori);
	loadActivityData();
    }//GEN-LAST:event_btnTambahAktivitasActionPerformed

    private void btnHapusAktivitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusAktivitasActionPerformed
        // TODO add your handling code here:
	int selectedRow = tabelAktivitas.getSelectedRow();
	if (selectedRow != -1) {
	    int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus aktivitas ini?", 
		"Konfirmasi Hapus Aktivitas", JOptionPane.YES_NO_OPTION);

	    if (confirm == JOptionPane.YES_OPTION) {
		int id = (int) tabelAktivitas.getValueAt(selectedRow, 0);
		deleteActivity(id);
		loadActivityData(); // Reload table after deletion
	    }
	} else {
	    JOptionPane.showMessageDialog(this, "Pilih aktivitas yang akan dihapus.");
	}
    }//GEN-LAST:event_btnHapusAktivitasActionPerformed

    private void btnEditAktivitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditAktivitasActionPerformed
        // TODO add your handling code here:
	int selectedRow = tabelAktivitas.getSelectedRow();
	if (selectedRow != -1) {
	    String nama = namaAktivitas.getText();
	    int durasi = Integer.parseInt(durasiMenit.getText());
	    int kalori = Integer.parseInt(kaloriTerbakarPerMenit.getText());
	    int id = Integer.parseInt(tabelAktivitas.getValueAt(selectedRow, 0).toString()); // Assuming the first column is the ID

	    editActivity(id,nama,durasi,kalori);
	}
	loadActivityData();
    }//GEN-LAST:event_btnEditAktivitasActionPerformed

    private void btnHitungKaloriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungKaloriActionPerformed
        // TODO add your handling code here:
	// Hitung total kalori yang dikonsumsi
	int totalKonsumsiKalori = hitungTotalKonsumsiKalori();

	// Hitung total kalori yang terbakar
	int totalKaloriTerbakar = hitungTotalKaloriTerbakar();

	// Hitung total kalori harian
	int totalKaloriHarian = totalKonsumsiKalori - totalKaloriTerbakar;

	// Tampilkan hasil di text field
	this.totalKonsumsiKalori.setText(String.valueOf(totalKonsumsiKalori));
	this.totalKaloriTerbakar.setText(String.valueOf(totalKaloriTerbakar));
	this.totalKaloriHarian.setText(String.valueOf(totalKaloriHarian));
    }//GEN-LAST:event_btnHitungKaloriActionPerformed
    
    private int hitungTotalKonsumsiKalori() {
	int totalKalori = 0;
	DefaultTableModel model = (DefaultTableModel) tabelMakanan.getModel();
	for (int i = 0; i < model.getRowCount(); i++) {
	    int jumlahGram = Integer.parseInt(model.getValueAt(i, 2).toString());
	    int kaloriPerGram = Integer.parseInt(model.getValueAt(i, 3).toString());
	    totalKalori += jumlahGram * kaloriPerGram;
	}
	return totalKalori;
    }

    private int hitungTotalKaloriTerbakar() {
	int totalKalori = 0;
	DefaultTableModel model = (DefaultTableModel) tabelAktivitas.getModel();
	for (int i = 0; i < model.getRowCount(); i++) {
	    int durasiMenit = Integer.parseInt(model.getValueAt(i, 2).toString());
	    int kaloriPerMenit = Integer.parseInt(model.getValueAt(i, 3).toString());
	    totalKalori += durasiMenit * kaloriPerMenit;
	}
	return totalKalori;
    }

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // TODO add your handling code here:
	totalKaloriTerbakar.setText("");
	totalKonsumsiKalori.setText("");
	totalKaloriHarian.setText("");
    }//GEN-LAST:event_btnResetActionPerformed

    private void totalKaloriTerbakarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalKaloriTerbakarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalKaloriTerbakarActionPerformed

    private void totalKonsumsiKaloriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalKonsumsiKaloriActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalKonsumsiKaloriActionPerformed

    private void totalKaloriHarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalKaloriHarianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalKaloriHarianActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(kaloriapp1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(kaloriapp1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(kaloriapp1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(kaloriapp1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new kaloriapp1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditAktivitas;
    private javax.swing.JButton btnEditMakanan;
    private javax.swing.JButton btnHapusAktivitas;
    private javax.swing.JButton btnHapusMakanan;
    private javax.swing.JButton btnHitungKalori;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnTambahAktivitas;
    private javax.swing.JButton btnTambahMakanan;
    private javax.swing.JTextField durasiMenit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTextField jumlahGram;
    private javax.swing.JTextField kaloriPerGram;
    private javax.swing.JTextField kaloriTerbakarPerMenit;
    private javax.swing.JTextField namaAktivitas;
    private javax.swing.JTextField namaMakanan;
    private javax.swing.JTable tabelAktivitas;
    private javax.swing.JTable tabelMakanan;
    private javax.swing.JTextField totalKaloriHarian;
    private javax.swing.JTextField totalKaloriTerbakar;
    private javax.swing.JTextField totalKonsumsiKalori;
    // End of variables declaration//GEN-END:variables
}
