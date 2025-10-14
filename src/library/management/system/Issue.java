package library.management.system;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class Issue extends javax.swing.JFrame {
   Connection con=Connect.Connection();
   PreparedStatement pst=null;
   ResultSet rs=null;
    public Issue() {
        initComponents();
         SimpleDateFormat  dat=new SimpleDateFormat("dd/MM/yyyy ");
         Date d=new Date();
         txtidate.setText(dat.format(d));
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtbook = new javax.swing.JTextField();
        txtstid = new javax.swing.JTextField();
        txtbname = new javax.swing.JTextField();
        txtidate = new javax.swing.JTextField();
        txtduedate = new javax.swing.JTextField();
        btnissue = new javax.swing.JButton();
        btnsearch = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/isue.jpg"))); // NOI18N
        jLabel1.setText("Issue Book");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 67, 190, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/close icon.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1073, 24, 41, 25));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Book ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 195, 74, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Student ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 260, 74, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Book Name");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 335, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Issue Date ");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 413, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Due Date");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 487, -1, -1));
        getContentPane().add(txtbook, new org.netbeans.lib.awtextra.AbsoluteConstraints(354, 195, 230, 30));
        getContentPane().add(txtstid, new org.netbeans.lib.awtextra.AbsoluteConstraints(354, 268, 230, 30));
        getContentPane().add(txtbname, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 340, 230, 30));
        getContentPane().add(txtidate, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 410, 230, 30));
        getContentPane().add(txtduedate, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 480, 220, 30));

        btnissue.setBackground(new java.awt.Color(255, 0, 0));
        btnissue.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnissue.setText("Issue");
        btnissue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnissueActionPerformed(evt);
            }
        });
        getContentPane().add(btnissue, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 560, -1, -1));

        btnsearch.setBackground(new java.awt.Color(255, 0, 0));
        btnsearch.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnsearch.setText("Search");
        btnsearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsearchActionPerformed(evt);
            }
        });
        getContentPane().add(btnsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(644, 199, -1, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/All Page Backgraound.jpg"))); // NOI18N
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1140, 770));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsearchActionPerformed
        // TODO add your handling code here:
        if(txtbook.getText().equals("")){
            JOptionPane.showMessageDialog(this,"all Fields are required");
            txtbook.requestFocus();
        } 
        else{
            try{
            pst=con.prepareStatement("Select * from book1 where id=?");
            pst.setString(1,txtbook.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                txtbname.setText(rs.getString(2));
            }
        }
        catch(SQLException ex){
                Logger.getLogger(Addbook.class.getName()).log(Level.SEVERE, null, ex);
          }
        }
    }//GEN-LAST:event_btnsearchActionPerformed

    private void btnissueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnissueActionPerformed
//        // TODO add your handling code here:
//        if(txtbook.getText().equals("")){
//            JOptionPane.showMessageDialog(this,"all Fields are required");
//            txtbook.requestFocus();
//        } 
//        else{
//            try {
//                pst=con.prepareStatement("Update book1 setatut ss=?,issue=?, duedate=?,stud1id=?  WHERE id = ?");
//                pst.setString(1,"Issued");
//                pst.setString(2,txtidate.getText());
//                pst.setString(3,txtduedate.getText());
//                pst.setString(4,txtstid.getText());
//                pst.setString(5, txtbook.getText()); // Book ID for WHERE clause
//                //pst.setString(4, txtbook.getText());
//                int updated = pst.executeUpdate(); // This actually runs the update
//
//                if (updated > 0) {
//                   JOptionPane.showMessageDialog(this, "Book Issued Successfully");
//                   txtbook.setText("");
//                   txtbname.setText("");
//                   txtstid.setText("");
//                   txtidate.setText("");
//                   txtduedate.setText("");
//                   } else {
//                      JOptionPane.showMessageDialog(this, "No matching book found to update");
//               }
//
//            } catch (SQLException ex) {
//                Logger.getLogger(Issue.class.getName()).log(Level.SEVERE, null, ex);
//            }
//            
//        }
  
    if (txtbook.getText().equals("") || txtstid.getText().equals("") || txtidate.getText().equals("") || txtduedate.getText().equals("")) {
    JOptionPane.showMessageDialog(this, "All fields are required");
    return;
}

try {
    // Fetch student details
    PreparedStatement psStudent = con.prepareStatement("SELECT * FROM stud1 WHERE id = ?");
    psStudent.setString(1, txtstid.getText());
    ResultSet rsStudent = psStudent.executeQuery();

    if (!rsStudent.next()) {
        JOptionPane.showMessageDialog(this, "Student not found");
        return;
    }

    // Fetch book details
    PreparedStatement psBook = con.prepareStatement("SELECT * FROM book1 WHERE id = ?");
    psBook.setString(1, txtbook.getText());
    ResultSet rsBook = psBook.executeQuery();

    if (!rsBook.next()) {
        JOptionPane.showMessageDialog(this, "Book not found");
        return;
    }

    // Insert into book_issue_log with status
    PreparedStatement pst = con.prepareStatement(
        "INSERT INTO book_issue_log (book_id, book_name, publisher, price, year, issue_date, due_date, student_id, student_name, course, branch, semester, status) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
    );

    pst.setString(1, rsBook.getString("id"));
    pst.setString(2, rsBook.getString("name"));
    pst.setString(3, rsBook.getString("publisher"));
    pst.setString(4, rsBook.getString("price"));
    pst.setString(5, rsBook.getString("year"));
    pst.setString(6, txtidate.getText());
    pst.setString(7, txtduedate.getText());
    pst.setInt(8, rsStudent.getInt("id"));
    pst.setString(9, rsStudent.getString("name"));
    pst.setString(10, rsStudent.getString("course"));
    pst.setString(11, rsStudent.getString("branch"));
    pst.setString(12, rsStudent.getString("semester"));
    pst.setString(13, "Issued"); // Status

    int inserted = pst.executeUpdate();

    if (inserted > 0) {
        // Optionally update book1 status
        PreparedStatement psUpdateBook = con.prepareStatement("UPDATE book1 SET status = ? WHERE id = ?");
        psUpdateBook.setString(1, "Issued");
        psUpdateBook.setString(2, txtbook.getText());
        psUpdateBook.executeUpdate();

        JOptionPane.showMessageDialog(this, "Book Issued and Logged Successfully");
        txtbook.setText("");
        txtbname.setText("");
        txtstid.setText("");
        txtidate.setText("");
        txtduedate.setText("");
    } else {
        JOptionPane.showMessageDialog(this, "Failed to issue book");
    }

} catch (SQLException ex) {
    Logger.getLogger(Issue.class.getName()).log(Level.SEVERE, null, ex);
}
    }//GEN-LAST:event_btnissueActionPerformed

    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Issue().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnissue;
    private javax.swing.JButton btnsearch;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JTextField txtbname;
    private javax.swing.JTextField txtbook;
    private javax.swing.JTextField txtduedate;
    private javax.swing.JTextField txtidate;
    private javax.swing.JTextField txtstid;
    // End of variables declaration//GEN-END:variables
}
