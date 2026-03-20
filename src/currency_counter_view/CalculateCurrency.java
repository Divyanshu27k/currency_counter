/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package currency_counter_view;

import currency_counter_controller.CurrencyDialogController;
import currency_counter_model.CurrencyEntry;
import currency_counter_model.CurrencyEntryItem;
import currency_counter_model.CurrencyNote;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author heett
 */
public class CalculateCurrency extends javax.swing.JDialog {

    /**
     * Creates new form CalculateCurrency
     */
    public CalculateCurrency(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        loadCurrencyNotes();
        enableLiveCalculation();
        enableDateCheck();
    }

    private void loadCurrencyNotes() {

        String[] notes = {
            "Rs 500",
            "Rs 200",
            "Rs 100",
            "Rs 50",
            "Rs 20",
            "Rs 10",
            "Misc (Rs 1 Coin)"
        };

        for (int i = 0; i < notes.length; i++) {
            tblCurrency.setValueAt(notes[i], i, 0); // Currency Notes
            tblCurrency.setValueAt(0, i, 1);        // Qty
            tblCurrency.setValueAt(0, i, 2);        // Amount
        }

        txtTotalAmt.setText("0");
    }

    private void enableLiveCalculation() {

        CurrencyDialogController controller = new CurrencyDialogController();

        tblCurrency.getModel().addTableModelListener(e -> {

            int row = e.getFirstRow();
            int col = e.getColumn();

            // Only when Quantity column is edited
            if (col == 1 && row >= 0) {

                try {
                    String label = tblCurrency.getValueAt(row, 0).toString();
                    int noteValue = extractNoteValue(label);

                    int qty = 0;
                    Object qtyObj = tblCurrency.getValueAt(row, 1);
                    if (qtyObj != null && !qtyObj.toString().trim().isEmpty()) {
                        qty = Integer.parseInt(qtyObj.toString());
                    }

                    CurrencyNote note = new CurrencyNote(noteValue, label);
                    CurrencyEntryItem item = new CurrencyEntryItem(note);
                    item.setQuantity(qty);

                    // 🔥 CALCULATION HAPPENS HERE
                    controller.onQuantityChanged(item);

                    // Update amount column
                    tblCurrency.setValueAt(item.getAmount(), row, 2);

                    // Recalculate total
                    int total = 0;
                    for (int i = 0; i < tblCurrency.getRowCount(); i++) {
                        Object amtObj = tblCurrency.getValueAt(i, 2);
                        if (amtObj != null) {
                            total += Integer.parseInt(amtObj.toString());
                        }
                    }

                    txtTotalAmt.setText(String.valueOf(total));

                } catch (Exception ex) {
                    // Ignore invalid input silently
                }
            }
        });
    }

    private void enableDateCheck() {

        CurrencyDialogController controller = new CurrencyDialogController();

        dateChooser.getDateEditor().addPropertyChangeListener("date", evt -> {

            if (dateChooser.getDate() == null) {
                return;
            }

            LocalDate selectedDate = dateChooser.getDate()
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            CurrencyEntry oldEntry = controller.loadEntryByDate(selectedDate);

            if (oldEntry != null) {

                // Entry exists → load into table
                loadEntryIntoTable(oldEntry);

                JOptionPane.showMessageDialog(this,
                        "Existing entry loaded for selected date.\nYou can edit and save.");

            } else {

                // No entry → reset table
                loadCurrencyNotes();
            }
        });
    }

    private int extractNoteValue(String label) {
        // Examples:
        // "Rs 500" → 500
        // "Misc (Rs 1 Coin)" → 1

        String digits = label.replaceAll("\\D+", "");
        return Integer.parseInt(digits);
    }

    private void loadEntryIntoTable(CurrencyEntry entry) {

        loadCurrencyNotes(); // reset first

        for (CurrencyEntryItem item : entry.getItems()) {

            for (int i = 0; i < tblCurrency.getRowCount(); i++) {

                String label = tblCurrency.getValueAt(i, 0).toString();
                int tableNoteValue = extractNoteValue(label);

                if (tableNoteValue == item.getNote().getValue()) {

                    tblCurrency.setValueAt(item.getQuantity(), i, 1);
                    tblCurrency.setValueAt(item.getAmount(), i, 2);
                    break;
                }
            }
        }

        txtTotalAmt.setText(String.valueOf(entry.getTotalAmount()));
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
        tblCurrency = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtTotalAmt = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnSubmit = new javax.swing.JButton();
        dateChooser = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblCurrency.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        tblCurrency.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Currency Notes", "Note Qty.", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCurrency.setRowHeight(18);
        jScrollPane1.setViewportView(tblCurrency);
        if (tblCurrency.getColumnModel().getColumnCount() > 0) {
            tblCurrency.getColumnModel().getColumn(0).setResizable(false);
            tblCurrency.getColumnModel().getColumn(2).setResizable(false);
        }

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("Calculate Currency");

        txtTotalAmt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel2.setText("Total Amt.");

        btnSubmit.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        btnSubmit.setText("Save");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3.setText("Date:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTotalAmt, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(33, 33, 33)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTotalAmt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addComponent(btnSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        // TODO add your handling code here:

        try {
            // 1️⃣ Controller
            CurrencyDialogController controller = new CurrencyDialogController();

            // 2️⃣ Create CurrencyEntry (MASTER)
            CurrencyEntry entry = new CurrencyEntry();

            // --- Date ---
            if (dateChooser.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Please select date");
                return;
            }

            LocalDate entryDate = dateChooser.getDate()
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            entry.setEntryDate(entryDate);

            // 3️⃣ Read JTable Data → CurrencyEntryItem List
            List<CurrencyEntryItem> items = new ArrayList<>();

            for (int i = 0; i < tblCurrency.getRowCount(); i++) {
                Object labelObj = tblCurrency.getValueAt(i, 0);
                if (labelObj == null) {
                    continue;
                }

                String label = labelObj.toString();

                int noteValue = extractNoteValue(label);

                int qty = 0;
                Object qtyObj = tblCurrency.getValueAt(i, 1);
                if (qtyObj != null && !qtyObj.toString().trim().isEmpty()) {
                    qty = Integer.parseInt(qtyObj.toString());
                }

                CurrencyNote note = new CurrencyNote(noteValue, label);
                CurrencyEntryItem item = new CurrencyEntryItem(note);
                item.setQuantity(qty);

                // calculate row amount
                controller.onQuantityChanged(item);

                items.add(item);

                // update amount back to table
                tblCurrency.setValueAt(item.getAmount(), i, 2);
            }

            entry.setItems(items);

            // 4️⃣ Calculate Total
            int total = controller.recalculateTotal(items);
            entry.setTotalAmount(total);

            // (optional) show total in UI label
            txtTotalAmt.setText(String.valueOf(total));

            // 5️⃣ SAVE (Validation + DB)
            controller.onSubmit(entry);

            // 6️⃣ SUCCESS
            JOptionPane.showMessageDialog(this,
                    "Currency record saved successfully\nTotal Amount: Rs " + total);

            dispose(); // close dialog

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btnSubmitActionPerformed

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
            java.util.logging.Logger.getLogger(CalculateCurrency.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CalculateCurrency.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CalculateCurrency.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CalculateCurrency.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                CalculateCurrency dialog = new CalculateCurrency(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSubmit;
    private com.toedter.calendar.JDateChooser dateChooser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCurrency;
    private javax.swing.JTextField txtTotalAmt;
    // End of variables declaration//GEN-END:variables
}
