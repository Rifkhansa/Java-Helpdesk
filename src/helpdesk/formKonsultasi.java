/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package helpdesk;

import database.koneksi;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author sedan
 */
public class formKonsultasi extends javax.swing.JFrame {

    /**
     * Creates new form formKonsultasi
     */
    public formKonsultasi() {
        initComponents();
        TampilDataPertanyaan();
    }
    
    DefaultTableModel model;
    String[][] kodegejala;
    
    //MENAMPILKAN DAFTAR PERTANYAAN PADA TABEL
    void TampilDataPertanyaan()
    {
        try{
            koneksi kon = new koneksi();
            Connection con = kon.getkoneksi();
            
            Statement stmt = con.createStatement();
            String queri = "SELECT * FROM datagejala ORDER BY Kode";
            ResultSet rs = stmt.executeQuery(queri);
            rs.last();

            int jumbaris = rs.getRow();
            String[][] datagejala = new String[jumbaris][2];
            kodegejala = new String[jumbaris][3];
            int index = 0;

            model = new DefaultTableModel(){
                public boolean isCellEditable(int rowIndex, int mColIndex) {
                    switch(mColIndex)
                    {
                    case 0:
                        return false;
                    case 1:
                        return true;
                    default:
                        return false;
                    }
                }

                public Class<?> getColumnClass(int column)
                {
                    switch(column)
                    {
                        case 0:
                            return String.class;
                        case 1:
                            return Boolean.class;
                        default:
                            return String.class;
                    }
                }
                };
            tabelPertanyaan.setModel(model);
            model.setRowCount(jumbaris);
            model.addColumn("Pertanyaan");
            model.addColumn("Jawaban (Ya/Tidak)");

            rs = stmt.executeQuery(queri);
            while(rs.next())
            {
                model.setValueAt("Apakah " + rs.getString("Nama").toLowerCase() 
                    +  " ? ", index, 0);
                model.setValueAt(false, index, 1);
                kodegejala[index][0] = rs.getString("Kode");
                kodegejala[index][1] = rs.getString("Nama");
                index++;
            }

        tabelPertanyaan.getColumnModel().getColumn(0).setPreferredWidth(350);
        tabelPertanyaan.getColumnModel().getColumn(1).setPreferredWidth(80);
        rs.close();
        con.close();
        } catch(Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }
    
    //UNTUK MENDAPATKAN DETAIL SEBUAH GANGGUAN
    public String[] getDetailGangguan(String kode)
    {
        String[] data = new String[4];
        try {
            System.out.println("Memulai koneksi...");

            koneksi kon = new koneksi();
            Connection con = kon.getkoneksi(); // Mengambil koneksi dari class koneksi
            
            Statement stmt = con.createStatement();
            String query = "SELECT * FROM datagangguan WHERE Kode_gangguan='" + kode + "'";

            ResultSet rs = stmt.executeQuery(query);
            int index = 0;
            String kodegangguan = "";
            while (rs.next()) {
                data[0] = rs.getString("Kode_gangguan");
                data[1] = rs.getString("Nama_gangguan");
                data[2] = rs.getString("Deskripsi");
                data[3] = rs.getString("Perbaikan");
            }
            rs.close();
            con.close();
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
        return data;
    }
    
    //Melakukan Diagnosa terhadap jawaban dari pertanyaan
    public void DiagnosaGangguan(String query)
    {
        try{
            koneksi kon = new koneksi();
            Connection con = kon.getkoneksi();
            
            System.out.println("DEBUG Query: " + query);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            int index = 0;
            String kodegangguan = "";
            while(rs.next())
            {
                kodegangguan = rs.getString("kodegangguan");
            }

            String[] detailgangguan = getDetailGangguan(kodegangguan);
            rs.close();
            con.close();

            if(!kodegangguan.isEmpty() && !kodegangguan.trim().isEmpty())
            {
                formDiagnosa form = new formDiagnosa(detailgangguan);
                //this.getParent().add(form);
                form.setVisible(true);
            }
            else
            {
                javax.swing.JOptionPane.showMessageDialog(rootPane,
                    "Status koneksi internet Anda stabil dan tidak terdeteksi adanya masalah atau gangguan.");
            }
        }
        catch(Exception ex)
        {
            javax.swing.JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelPertanyaan = new javax.swing.JTable();
        diagnosa = new javax.swing.JButton();
        home = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("yang dialami oleh anda. (Beri tanda centang untuk menjawab \"YA\".)");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 160, 490, 30));

        jLabel3.setBackground(new java.awt.Color(102, 204, 255));
        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Silahkan jawab pertanyaan berikut ini untuk melakukan konsultasi guna mengetahui gangguan internet ");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 140, 730, 30));

        tabelPertanyaan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pertanyaan", "Jawaban (Ya/Tidak)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelPertanyaan.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tabelPertanyaan);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 210, 840, 370));

        diagnosa.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        diagnosa.setText("Diagnosa");
        diagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                diagnosaActionPerformed(evt);
            }
        });
        getContentPane().add(diagnosa, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 600, 100, 30));

        home.setBorder(null);
        home.setContentAreaFilled(false);
        home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeActionPerformed(evt);
            }
        });
        getContentPane().add(home, new org.netbeans.lib.awtextra.AbsoluteConstraints(1060, 570, 60, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gambar/konsultasi.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, 650));

        setSize(new java.awt.Dimension(1166, 695));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void diagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_diagnosaActionPerformed
       int centang=0;
        String query="SELECT kodegangguan FROM data_gejala_gangguan WHERE ";
        String kode="";
        for(int i=0;i<tabelPertanyaan.getRowCount();i++)
        {
            Boolean x=Boolean.valueOf(tabelPertanyaan.getModel().getValueAt(i, 1).toString());

            if(x==true){
                kode+="kodegejala LIKE '%"+kodegejala[i][0]+"%' AND ";
            }
        }
        kode=kode.substring(0,kode.length()-5);
        query=query+kode;
        DiagnosaGangguan(query);     // TODO add your handling code here:
    }//GEN-LAST:event_diagnosaActionPerformed

    private void homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeActionPerformed
    home hm = new home();
    hm.setVisible(true);
    dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_homeActionPerformed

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
            java.util.logging.Logger.getLogger(formKonsultasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(formKonsultasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(formKonsultasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(formKonsultasi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new formKonsultasi().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton diagnosa;
    private javax.swing.JButton home;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelPertanyaan;
    // End of variables declaration//GEN-END:variables
}
