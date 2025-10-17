package library.management.system;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReturnBook extends javax.swing.JFrame {
   Connection con=Connect.Connection();
   PreparedStatement pst=null;
   ResultSet rs=null;
   
    public ReturnBook() {
        initComponents();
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
        jLabel7 = new javax.swing.JLabel();
        btnreturn = new javax.swing.JButton();
        txtstudid = new javax.swing.JTextField();
        txtbookid = new javax.swing.JTextField();
        txtbookname = new javax.swing.JTextField();
        txtstudname = new javax.swing.JTextField();
        txtidate = new javax.swing.JTextField();
        txtduedate = new javax.swing.JTextField();
        btnsearch = new javax.swing.JButton();
        txtstid = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/isue.jpg"))); // NOI18N
        jLabel1.setText("Return Book");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 220, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/close icon.png"))); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1075, 20, 41, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Student ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 200, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Book ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 270, 79, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Book Name");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 340, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Student Name");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 420, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Issue Date");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 500, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Due Date");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 580, 73, -1));

        btnreturn.setBackground(new java.awt.Color(204, 0, 0));
        btnreturn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnreturn.setForeground(new java.awt.Color(255, 255, 255));
        btnreturn.setText("Return");
        btnreturn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnreturnActionPerformed(evt);
            }
        });
        getContentPane().add(btnreturn, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 660, -1, -1));

        txtstudid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtstudidActionPerformed(evt);
            }
        });
        getContentPane().add(txtstudid, new org.netbeans.lib.awtextra.AbsoluteConstraints(291, 198, 230, 30));
        getContentPane().add(txtbookid, new org.netbeans.lib.awtextra.AbsoluteConstraints(291, 263, 230, 32));
        getContentPane().add(txtbookname, new org.netbeans.lib.awtextra.AbsoluteConstraints(291, 341, 230, 32));

        txtstudname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtstudnameActionPerformed(evt);
            }
        });
        getContentPane().add(txtstudname, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, 230, 37));

        txtidate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtidateActionPerformed(evt);
            }
        });
        getContentPane().add(txtidate, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 500, 230, 33));
        getContentPane().add(txtduedate, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 580, 230, 32));

        btnsearch.setBackground(new java.awt.Color(204, 0, 0));
        btnsearch.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnsearch.setForeground(new java.awt.Color(255, 255, 255));
        btnsearch.setText("Search");
        btnsearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsearchActionPerformed(evt);
            }
        });
        getContentPane().add(btnsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 200, -1, -1));

        txtstid.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/All Page Backgraound.jpg"))); // NOI18N
        getContentPane().add(txtstid, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, -10, 1130, 790));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtidateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtidateActionPerformed

    private void txtstudnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtstudnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtstudnameActionPerformed

    private void txtstudidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtstudidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtstudidActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsearchActionPerformed
        // TODO add your handling code here:
//        if(txtstudid.getText().equals("")){
//            JOptionPane.showMessageDialog(this,"all Fields are required");
//            txtstudid.requestFocus();
//        } 
//        else{
//            try {
//                pst=con.prepareStatement("SELECT stud1.id, stud1.name, book1.id, book1.name, book1.issue, book1.duedate " +
//    "FROM stud1 INNER JOIN book1 ON stud1.id = book1.stud1id " +
//    "WHERE stud1.id = ?"
//
//);
//                pst.setString(1,txtstudid.getText());
//                rs=pst.executeQuery();
//                if(rs.next()){
//                    txtbookid.setText(rs.getString(3));
//                    txtstudname.setText(rs.getString(2));
//                    txtduedate.setText(rs.getString(6));
//                    txtbookname.setText(rs.getString(4));
//                    txtidate.setText(rs.getString(5));
//                }
//                else{
//                JOptionPane.showMessageDialog(this,"Please enter valid student id");
//                
//                }   
//         
//            } catch (java.sql.SQLException ex) {
//                Logger.getLogger(Issue.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
if (txtstudid.getText().equals("")) {
    JOptionPane.showMessageDialog(this, "All fields are required");
    txtstudid.requestFocus();
} else {
    try {
        pst = con.prepareStatement(
            "SELECT book_id, book_name, issue_date, due_date, student_name " +
            "FROM book_issue_log " +
            "WHERE student_id = ? AND returned = FALSE"
        );
        pst.setInt(1, Integer.parseInt(txtstudid.getText()));
        rs = pst.executeQuery();

        boolean found = false;
       while (rs.next()) {
    // You can either display the first one or populate a table/list
        txtbookid.setText(rs.getString("book_id"));
        txtbookname.setText(rs.getString("book_name"));
        txtidate.setText(rs.getString("issue_date"));
        txtduedate.setText(rs.getString("due_date"));
        txtstudname.setText(rs.getString("student_name"));
        found = true;
        break; // Remove this if you want to show all books in a table
}

if (!found) {
    JOptionPane.showMessageDialog(this, "No active issued book found for this student");
}


    } catch (SQLException ex) {
        Logger.getLogger(Issue.class.getName()).log(Level.SEVERE, null, ex);
    }
}
    }//GEN-LAST:event_btnsearchActionPerformed

    private void btnreturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnreturnActionPerformed
        // TODO add your handling code here:
        if (txtstudid.getText().equals("") || txtbookid.getText().equals("")) {
        JOptionPane.showMessageDialog(this, "All fields are required");
        txtstudid.requestFocus();
        return;
    }

    try {
        // Step 1: Check if the book is issued and not yet returned
        PreparedStatement psCheck = con.prepareStatement(
            "SELECT * FROM book_issue_log WHERE book_id = ? AND student_id = ? AND returned = FALSE"
        );
        psCheck.setString(1, txtbookid.getText());
        psCheck.setInt(2, Integer.parseInt(txtstudid.getText()));
        ResultSet rsCheck = psCheck.executeQuery();

        if (!rsCheck.next()) {
            JOptionPane.showMessageDialog(this, "No active issued book found for this student");
            return;
        }

        // Step 2: Update book_issue_log to mark as returned
        PreparedStatement pstReturn = con.prepareStatement(
            "UPDATE book_issue_log SET returned = TRUE, status = 'Returned' " +
            "WHERE book_id = ? AND student_id = ? AND returned = FALSE"
        );
        pstReturn.setString(1, txtbookid.getText());
        pstReturn.setInt(2, Integer.parseInt(txtstudid.getText()));
        pstReturn.executeUpdate();

        // Step 3: Reset book1 status and clear issue details
        PreparedStatement pstBookReset = con.prepareStatement(
            "UPDATE book1 SET status = 'Returned', stud1id = NULL, issue = '', duedate = '' WHERE id = ?"
        );
        pstBookReset.setString(1, txtbookid.getText());
        pstBookReset.executeUpdate();

        // Step 4: Clear form fields
        JOptionPane.showMessageDialog(this, "Book Returned Successfully");
        txtidate.setText("");
        txtbookid.setText("");
        txtbookname.setText("");
        txtstudid.setText("");
        txtstudname.setText("");
        txtduedate.setText("");

    } catch (SQLException ex)
    {
        Logger.getLogger(ReturnBook.class.getName()).log(Level.SEVERE, null, ex);
    }


  


//    if (txtstudid.getText().equals("")) {
//        JOptionPane.showMessageDialog(this, "All fields are required");
//        txtstudid.requestFocus();
//    } else {
//        try {
//            pst = con.prepareStatement("UPDATE book1 SET status=?, issue=?, duedate=?, stud1id=? WHERE id=?");
//
//            pst.setString(1, "Returned"); // Use "Returned" instead of "Issued"
//            pst.setString(2, "");         // Clear issue date
//            pst.setString(3, "");         // Clear due date
//            pst.setNull(4, java.sql.Types.INTEGER); // Set stud1id to NULL
//            pst.setString(5, txtbookid.getText());  // Book ID
//
//            int updated = pst.executeUpdate();
//            if (updated > 0) {
//                JOptionPane.showMessageDialog(this, "Book Returned Successfully");
//                txtidate.setText("");
//                txtbookid.setText("");
//                txtbookname.setText("");
//                txtstudid.setText("");
//                txtstudname.setText("");
//                txtduedate.setText("");
//            } else {
//                JOptionPane.showMessageDialog(this, "No matching book found to update");
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(ReturnBook.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }

    }//GEN-LAST:event_btnreturnActionPerformed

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
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReturnBook().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnreturn;
    private javax.swing.JButton btnsearch;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JTextField txtbookid;
    private javax.swing.JTextField txtbookname;
    private javax.swing.JTextField txtduedate;
    private javax.swing.JTextField txtidate;
    private javax.swing.JLabel txtstid;
    private javax.swing.JTextField txtstudid;
    private javax.swing.JTextField txtstudname;
    // End of variables declaration//GEN-END:variables
}
