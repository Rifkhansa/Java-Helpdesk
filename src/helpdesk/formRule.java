/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package helpdesk;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import database.koneksi;
/**
 *
 * @author sedan
 */
public class formRule extends javax.swing.JFrame {

    /**
     * Creates new form formRule
     */
    public formRule() {
        initComponents();
        TampilDataGangguan();
        TampilDataGejala();
    }
    
//    String driver = "org.mariadb.jdbc.Driver";
//    String db = "jdbc:mariadb://localhost:3306/helpdesk";
//    String user = "root";
//    String password = "";
    DefaultTableModel model1;
    DefaultTableModel model2;
    
    
//    public void TampilDataGangguan()
//    {
//        try{
//            Class.forName(driver);
//            Connection con = DriverManager.getConnection(db, user, password);
//            Statement stmt = con.createStatement();
//            String query="SELECT * FROM datagangguan ORDER BY Kode";
//            ResultSet rs = stmt.executeQuery(query);
//            int index = 0;
//
//            comboGangguan.addItem(" ");
//            while(rs.next())
//            {
//                comboGangguan.addItem(rs.getString("Kode"));
//            }
//            rs.close();
//            con.close();
//        }catch(Exception ex)
//        {
//            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
//        }
//    }
    

public void TampilDataGangguan() {
    try {
        System.out.println("Memulai koneksi...");

        koneksi kon = new koneksi();
        Connection con = kon.getkoneksi(); // Mengambil koneksi dari class koneksi

        if (con != null) {
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String query = "SELECT * FROM datagangguan ORDER BY Kode_gangguan";
            System.out.println("Eksekusi query: " + query);
            ResultSet rs = stmt.executeQuery(query);

            comboGangguan.removeAllItems(); // Optional: kosongkan dulu jika perlu
            comboGangguan.addItem("Pilih Gangguan");

            while (rs.next()) {
                String kode = rs.getString("Kode_gangguan");
                System.out.println("Menambahkan: " + kode);
                comboGangguan.addItem(kode);
            }

            rs.close();
            stmt.close();
            con.close(); // bisa opsional kalau single-use
        } else {
            JOptionPane.showMessageDialog(rootPane, "Koneksi database gagal.");
        }
    } catch (Exception ex) {
        ex.printStackTrace(); // tampilkan error detail di console
        JOptionPane.showMessageDialog(rootPane, "Gagal menampilkan data gangguan: " + ex.getMessage());
    }
}


    
    public void SimpanData(String kodegejala, String kodegangguan)
    {
        try{
            database.koneksi kon = new database.koneksi();
            Connection con = kon.getkoneksi(); // Ambil koneksi dari class koneksi
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String query = "INSERT INTO data_gejala_gangguan(kodegejala, kodegangguan) " +
                           "VALUES('" + kodegejala + "','" + kodegangguan + "')";

            stmt.executeUpdate(query);
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Data tersimpan");
        }catch(Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
    
    public void UpdateData(String kodegejala, String kodegangguan)
    {
        try{
            database.koneksi kon = new database.koneksi();
            Connection con = kon.getkoneksi(); // Ambil koneksi dari class koneksi
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String query = "UPDATE data_gejala_gangguan SET " +
                           "kodegejala='" + kodegejala + "' " +
                           "WHERE kodegangguan='" + kodegangguan + "'";

            stmt.executeUpdate(query);
            javax.swing.JOptionPane.showMessageDialog(rootPane, "Data terupdate");
        }catch(Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
    
    public boolean isDataEksis(String kodegejala, String kodegangguan)
    {
        boolean hasil = false;
        int ndata = 0;
        try{
            database.koneksi kon = new database.koneksi();
            Connection con = kon.getkoneksi(); // Ambil koneksi dari class koneksi
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String query = "SELECT * FROM data_gejala_gangguan WHERE " +
                           "kodegangguan='" + kodegangguan + "'";
            ResultSet rs = stmt.executeQuery(query);

            while(rs.next())
            {
                ndata++;
            }
            rs.close();
            con.close();
        }catch(Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }

        if(ndata > 0)
            hasil = true;
        else
            hasil = false;

        return hasil;
    }

    void TampilDataGejala()
    {
        try{
            database.koneksi kon = new database.koneksi();
            Connection con = kon.getkoneksi(); // Ambil koneksi dari class koneksi
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String query="SELECT * FROM datagejala ORDER BY Kode";
            ResultSet rs = stmt.executeQuery(query);
            rs.last();
            
            int jumbaris = rs.getRow();
            String[] titleKolom = {"Kode", "Gejala"};
            String[][] datagejala = new String[jumbaris][3];
            int index = 0;

            model1 = new DefaultTableModel() {
                public boolean isCellEditable(int rowIndex, int mColIndex) {
                    return false;
                }
            };
            model2 = new DefaultTableModel() {
                public boolean isCellEditable(int rowIndex, int mColIndex) {
                    return false;
                }
            };
            model2.setNumRows(jumbaris);
            model2.addColumn("Kode");
            model2.addColumn("Gejala");
            tabelGejalaGangguan.setModel(model2);

        rs = stmt.executeQuery(query);
        while (rs.next())
        {
            datagejala[index][0] = rs.getString("Kode");
            datagejala[index][1] = rs.getString("Nama");

            index++;
        }

        model1.setDataVector(datagejala, titleKolom);
        tabelDataGejala.setModel(model1);

        tabelDataGejala.getColumnModel().getColumn(0).setPreferredWidth(100);
        tabelDataGejala.getColumnModel().getColumn(1).setPreferredWidth(150);

        rs.close();
        con.close();
        } catch (Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
    
    public String[] getDetailGejala(String kode)
    {
        String[] data = new String[2];
        try{
            database.koneksi kon = new database.koneksi();
            Connection con = kon.getkoneksi(); // Ambil koneksi dari class koneksi
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String queri = "SELECT * FROM datagejala WHERE Kode='" + kode + "'";
            ResultSet rs = stmt.executeQuery(queri);

            while(rs.next())
            {
                data[0] = rs.getString("Nama");
            }
            rs.close();
            con.close();
        }catch(Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
        return data;
    }

    void TampilDataGejalaGangguan(String kodegangguan)
    {
        try{
            database.koneksi kon = new database.koneksi();
            Connection con = kon.getkoneksi(); // Ambil koneksi dari class koneksi
            System.out.println("Koneksi berhasil");

            Statement stmt = con.createStatement();
            String queri = "SELECT * FROM data_gejala_gangguan WHERE " +
                           "kodegangguan='" + kodegangguan + "'";
            ResultSet rs = stmt.executeQuery(queri);

            int jumbaris = tabelDataGejala.getRowCount();
            String[] titleKolom = {"Kode", "Gejala"};
            String[][] datagejala = new String[jumbaris][3];
            int index = 0;
            String[] detailgejala = new String[2];
            String kodegejala = "";
            model2 = new DefaultTableModel() {
                public boolean isCellEditable(int rowIndex, int mColIndex) {
                    return false;
                }
            };
            model2.setRowCount(jumbaris);
        
            while(rs.next())
            {
                kodegejala = rs.getString("kodegejala");
                int count = 0, fromIndex = 0, pos1 = 0, pos2 = 0;

                while ((fromIndex = kodegejala.indexOf(",", fromIndex)) != -1) {
                    System.out.println("Ditemukan pada indeks : " + fromIndex);
                    pos2 = fromIndex;
                    detailgejala = getDetailGejala(kodegejala.substring(pos1, pos2));
                    datagejala[index][0] = kodegejala.substring(pos1, pos2);
                    datagejala[index][1] = detailgejala[0];
                    datagejala[index][2] = detailgejala[1];

                    pos1 = pos2 + 1;
                    count++;
                    fromIndex++;
                    index++;
                }

                detailgejala = getDetailGejala(kodegejala.substring(pos1));
                datagejala[index][0] = kodegejala.substring(pos1);
                datagejala[index][1] = detailgejala[0];
                datagejala[index][2] = detailgejala[1];
            }

            model2.setDataVector(datagejala, titleKolom);
            tabelGejalaGangguan.setModel(model2);

            tabelGejalaGangguan.getColumnModel().getColumn(0).setPreferredWidth(100);
            tabelGejalaGangguan.getColumnModel().getColumn(1).setPreferredWidth(150);

            rs.close();
            con.close();
            
        }catch(Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
    
    public int getJumlahGejala()
    {
        int jumlah = 0;
        for(int i = 0; i < tabelGejalaGangguan.getRowCount(); i++)
        {
            try{
                if(!tabelGejalaGangguan.getModel().getValueAt(i, 0).toString().isEmpty())
                {
                    jumlah++;
                }
            }catch(Exception ex){
               continue;
            }
        }
        return jumlah;
    }


    



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabelDataGejala = new javax.swing.JTable();
        btnSimpan = new javax.swing.JButton();
        about = new javax.swing.JButton();
        hasilDiagnosa = new javax.swing.JButton();
        rule = new javax.swing.JButton();
        gejala = new javax.swing.JButton();
        gangguan = new javax.swing.JButton();
        home = new javax.swing.JButton();
        pengguna = new javax.swing.JButton();
        comboGangguan = new javax.swing.JComboBox<>();
        remove = new javax.swing.JButton();
        add = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelGejalaGangguan = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        txtRule = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tabelDataGejala.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Gejala", "Gejala"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelDataGejala.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tabelDataGejala);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 340, 240, 270));

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        getContentPane().add(btnSimpan, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 280, 100, 30));

        about.setBorder(null);
        about.setContentAreaFilled(false);
        about.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aboutActionPerformed(evt);
            }
        });
        getContentPane().add(about, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 540, 210, 40));

        hasilDiagnosa.setBorder(null);
        hasilDiagnosa.setContentAreaFilled(false);
        hasilDiagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hasilDiagnosaActionPerformed(evt);
            }
        });
        getContentPane().add(hasilDiagnosa, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, 210, 30));

        rule.setBorder(null);
        rule.setContentAreaFilled(false);
        rule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ruleActionPerformed(evt);
            }
        });
        getContentPane().add(rule, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 400, 190, 40));

        gejala.setBorder(null);
        gejala.setContentAreaFilled(false);
        gejala.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gejalaActionPerformed(evt);
            }
        });
        getContentPane().add(gejala, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 330, 180, 30));

        gangguan.setBorder(null);
        gangguan.setContentAreaFilled(false);
        gangguan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gangguanActionPerformed(evt);
            }
        });
        getContentPane().add(gangguan, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, 190, 30));

        home.setBorder(null);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        getContentPane().add(home, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 570, 50, 50));

        pengguna.setBorder(null);
        pengguna.setContentAreaFilled(false);
        pengguna.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                penggunaActionPerformed(evt);
            }
        });
        getContentPane().add(pengguna, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 190, 30));

        comboGangguan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboGangguanItemStateChanged(evt);
            }
        });
        comboGangguan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboGangguanActionPerformed(evt);
            }
        });
        getContentPane().add(comboGangguan, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 170, 300, 40));

        remove.setText("<<");
        remove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeActionPerformed(evt);
            }
        });
        getContentPane().add(remove, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 470, 70, 30));

        add.setText(">>");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        getContentPane().add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 430, 70, 30));

        jLabel2.setText("Daftar Gejala");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 320, -1, -1));

        tabelGejalaGangguan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Gejala", "Gejala"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelGejalaGangguan.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(tabelGejalaGangguan);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 340, 260, 270));

        jLabel3.setText("Gejala Gangguan");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 320, -1, -1));
        getContentPane().add(txtRule, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 230, 300, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gambar/rule.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1140, 640));

        setSize(new java.awt.Dimension(1157, 687));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void aboutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aboutActionPerformed
    formAbout fa = new formAbout();
    fa.setVisible(true);
    dispose();  // TODO add your handling code here:
    }//GEN-LAST:event_aboutActionPerformed

    private void hasilDiagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hasilDiagnosaActionPerformed
    formKonsultasi fd = new formKonsultasi();
    fd.setVisible(true);
    dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_hasilDiagnosaActionPerformed

    private void ruleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ruleActionPerformed
    formRule fr = new formRule();
    fr.setVisible(true);
    dispose();       // TODO add your handling code here:
    }//GEN-LAST:event_ruleActionPerformed

    private void gejalaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gejalaActionPerformed
    formGejala fgj = new formGejala();
    fgj.setVisible(true);
    dispose();      // TODO add your handling code here:
    }//GEN-LAST:event_gejalaActionPerformed

    private void gangguanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gangguanActionPerformed
    formGangguan fg = new formGangguan();
    fg.setVisible(true);
    dispose();       // TODO add your handling code here:
    }//GEN-LAST:event_gangguanActionPerformed

    private void penggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_penggunaActionPerformed
    formPengguna fp = new formPengguna();
    fp.setVisible(true);
    dispose();  // TODO add your handling code here:
    }//GEN-LAST:event_penggunaActionPerformed

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
    home hm = new home();
    hm.setVisible(true);
    dispose();    // TODO add your handling code here:
    }//GEN-LAST:event_homeActionPerformed

    private void removeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeActionPerformed
    int[] pos=tabelGejalaGangguan.getSelectedRows();
    Vector kode=new Vector();
    Vector gejala=new Vector();
    int data=0;
    
    for(int i=0;i<tabelGejalaGangguan.getRowCount();i++)
    {
        try{
            if(!tabelGejalaGangguan.getModel().getValueAt(i,
                0).toString().isEmpty())
            {
                kode.add(tabelGejalaGangguan.getModel().getValueAt(i,
                    0).toString());
                gejala.add(tabelGejalaGangguan.getModel().getValueAt(i,
                    1).toString());
            }
        }catch(Exception ex)
        {
            continue;
        }
    }
    
    Vector kodetmp=new Vector(kode);
    Vector gejalatmp=new Vector(gejala);
    
    for(int i=0;i<pos.length;i++)
    {
        kodetmp.removeElement(kode.elementAt(pos[i]));
        gejalatmp.removeElement(gejala.elementAt(pos[i]));
        
        model2.removeRow(pos[i]);
    }
    
    model2.setRowCount(tabelDataGejala.getRowCount());
    
    for(int i=0;i<kodetmp.size();i++)
    {
        model2.setValueAt(kodetmp.elementAt(i), i, 0);
        model2.setValueAt(gejalatmp.elementAt(i),i,1);
    }
    tabelGejalaGangguan.setModel(model2);// TODO add your handling code here:
    }//GEN-LAST:event_removeActionPerformed

    private void comboGangguanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboGangguanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboGangguanActionPerformed

    private void comboGangguanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboGangguanItemStateChanged
        // TODO add your handling code here:
        int pos=comboGangguan.getSelectedIndex();
        
        if(pos==1)
        {
            txtRule.setText("Kabel Fiber Optic Rusak");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==2)
        {
            txtRule.setText("Router Distribusi Mati");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==3) {
            txtRule.setText("Modem Mati/Rusak");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==4)
        {
            txtRule.setText("Kabel LAN dari Modem ke Router\n" +
"Tidak Tersambung/Bermasalah");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==5)
        {
            txtRule.setText("Router Mati/Rusak");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==6)
        {
            txtRule.setText("Kabel LAN Dari Router ke Switch\n" +
"Tidak Tersambung");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==7)
        {
            txtRule.setText("Switch Mati/Rusak");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==8)
        {
            txtRule.setText("Perangkat Modem Router dan Switch Hang");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==9)
        {
            txtRule.setText("Looping");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==10)
        {
            txtRule.setText("Kabel LAN dari Switch ke Access\n" +
"Point Tidak Tersambung");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==11)
        {
            txtRule.setText("Perangkat Access Point Rusak/Mati");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==12)
        {
            txtRule.setText("Perangkat Access Point Hang");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==13)
        {
            txtRule.setText("LAN Card Komputer Rusak/Bermasalah");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==14)
        {
            txtRule.setText("HUB Mati/Rusak");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
        else if(pos==15)
        {
            txtRule.setText("Kabel LAN dari HUB ruangan ke\n" +
"Komputer Tidak Tersambung");
            TampilDataGejalaGangguan(comboGangguan.getSelectedItem().toString());
        }
            else
            txtRule.setText("");      
    }//GEN-LAST:event_comboGangguanItemStateChanged

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        // TODO add your handling code here:
        int[] pos=tabelDataGejala.getSelectedRows();
        int baris = getJumlahGejala();
        
        for(int i=0;i<pos.length;i++)
        {
            String kode = tabelDataGejala.getModel().getValueAt(pos[i], 0).toString();
            String gejala = tabelDataGejala.getModel().getValueAt(pos[i], 1).toString();
            
            model2.setValueAt(kode, i+baris, 0);
            model2.setValueAt(gejala, i+baris, 1);
        }
        tabelGejalaGangguan.setModel(model2);
    }//GEN-LAST:event_addActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // TODO add your handling code here:
        int jumgejala=getJumlahGejala();
        String kodegejala="";
        String kodegangguan;

        if(comboGangguan.getSelectedIndex()!=0 &&
           !txtRule.getText().isEmpty())
        {
            if(jumgejala>0)
            {
                for(int i=0;i<tabelGejalaGangguan.getRowCount();i++)
                {
                    try{
                        if(!tabelGejalaGangguan.getModel().getValueAt(i,
                            0).toString().isEmpty())
                        {
                            kodegejala+=tabelGejalaGangguan.getModel().getValueAt(i,
                                0).toString()+",";
                        }
                    }catch(Exception ex)
                    {
                        continue;
                    }
                }
                kodegejala=kodegejala.substring(0,kodegejala.length()-1);
                kodegangguan=comboGangguan.getSelectedItem().toString();

                if(isDataEksis(kodegejala,kodegangguan)==false)
                    SimpanData(kodegejala,kodegangguan);
                else
                    UpdateData(kodegejala,kodegangguan);
            }else{
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                    "Silahkan pilih gejala untuk gangguan yang dipilih");
            }
        }
        else
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane,
                "Silahkan pilih kode gangguan terlebih dahulu");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    
    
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
            java.util.logging.Logger.getLogger(formRule.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(formRule.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(formRule.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(formRule.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formRule().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton about;
    private javax.swing.JButton add;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> comboGangguan;
    private javax.swing.JButton gangguan;
    private javax.swing.JButton gejala;
    private javax.swing.JButton hasilDiagnosa;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton pengguna;
    private javax.swing.JButton remove;
    private javax.swing.JButton rule;
    private javax.swing.JTable tabelDataGejala;
    private javax.swing.JTable tabelGejalaGangguan;
    private javax.swing.JTextField txtRule;
    // End of variables declaration//GEN-END:variables
}
