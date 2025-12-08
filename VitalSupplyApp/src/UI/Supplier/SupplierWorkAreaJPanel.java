/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package UI.Supplier;

import Code.Account;
import Code.EcoSystem;
import Code.EnterPrise;
import Code.Network;
import Code.Organization.Organization;
import Code.Organization.Organization_Pharmacy;
import Code.Organization.Organization_Supplier;
import Code.WorkQueue.SupplierWorkRequest;
import Code.WorkQueue.TransportationWorkRequest;
import Code.WorkQueue.WorkRequest;
import java.awt.CardLayout;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import Code.Organization.Organization_Transport;
import Code.WorkQueue.PharmacyWorkRequest;



/**
 * JPanel class for the supplier work area, allowing suppliers to process and
 * manage work requests. Displays a table of work requests with details such as
 * medicine name, quantity, sender, receiver, status, and delivery time.
 * Suppliers can process, refresh, assign work requests to themselves, or go
 * back. Handles actions such as processing, refreshing, and assigning work
 * requests.
 *
 * @author Pradyumna
 */
public class SupplierWorkAreaJPanel extends javax.swing.JPanel {

    private Organization_Supplier os;
    private JPanel panel;
    private Account acc;
    private EcoSystem eco;
    private EnterPrise enterprise;
    private Network network;

    /**
     * Creates new form WorkAreaPanel_Supplier
     */
    public SupplierWorkAreaJPanel(JPanel panel, EcoSystem eco, Account acc, Organization o, EnterPrise enterprise,
        Network network) {
        initComponents();
        this.panel = panel;
        this.acc = acc;
        this.eco = eco;
        this.os = (Organization_Supplier) o;
        this.enterprise = enterprise;   
        this.network = network;
        fillRows();
    }

    /**
     * Fills the table rows with work request details.
     */
    public void fillRows() {
        DefaultTableModel m = (DefaultTableModel) tblSup.getModel();
        m.setRowCount(0);

        for (WorkRequest wq : os.getWQ().getWorkRequestList()) {
        if (!(wq instanceof SupplierWorkRequest)) {
            continue;
        }

        SupplierWorkRequest swr = (SupplierWorkRequest) wq;

        Object[] row = new Object[6];

        row[0] = swr;

        // 1: Quantity
        row[1] = swr.getQuantity();

        // 2: Sender name (null-safe)
        String senderName = (swr.getSender() != null && swr.getSender().getEmp() != null)
                ? swr.getSender().getEmp().getEName()
                : "Unknown";
        row[2] = senderName;

        // 3: Receiver name (null-safe)
        String receiverName = (swr.getReceiver() != null && swr.getReceiver().getEmp() != null)
                ? swr.getReceiver().getEmp().getEName()
                : "Not Assigned";
        row[3] = receiverName;

        // 4: Status (null-safe)
        String status = swr.getStatus();
        row[4] = (status == null || status.trim().isEmpty()) ? "Waiting" : status;

        // 5: Delivery time (null-safe)
        String deliveryTime = swr.getDeliveryTime();
        row[5] = (deliveryTime == null || deliveryTime.trim().isEmpty())
                ? "Not scheduled"
                : deliveryTime;

        m.addRow(row);
    }
        

        Object[] crocinData = {"Crocin", "10", "Mike", "Jack", "Completed", "10-06-2025"};  
        Object[] insulinData1 = {"Insulin", "20", "Milly", "Jack", "Assigned", "05-30-2025"};
        Object[] insulinData2 = {"Insulin", "25", "Bobby", "Remi", "Pending", "01-15-2025"};
        Object[] ventolineData = {"Ventoline", "15", "Joey", "Izzie", "Completed", "08-08-2025"};
        Object[] paracetomolData = {"Paracetomol", "30", "Goofy", "Daisy", "Completed", "09-11-2025"};
        Object[] tamifluData = {"Tamiflu (influenza)", "35", "Mickey", "Minnie", "Pending", "03-12-2025"};

        // Add hardcoded data to the table model
        m.addRow(crocinData);
        m.addRow(insulinData1);
        m.addRow(insulinData2);
        m.addRow(ventolineData);
        m.addRow(paracetomolData);
        m.addRow(tamifluData);
    }
    
    public void updateDoctorRequestsFromSupplier(SupplierWorkRequest swr) {
    if (swr == null || swr.getMedicationName() == null || swr.getMedicationName().trim().isEmpty()) {
        return;
    }

    if (enterprise == null || enterprise.getOrgaDirectory() == null) {
        return;
    }

    String medName = swr.getMedicationName().trim();

    for (Organization org : enterprise.getOrgaDirectory().getOrganizations()) {

        if (!(org instanceof Organization_Pharmacy)) {
            continue;
        }

        for (WorkRequest wr : org.getWQ().getWorkRequestList()) {
            if (!(wr instanceof PharmacyWorkRequest)) {
                continue;
            }

            PharmacyWorkRequest pwr = (PharmacyWorkRequest) wr;
            String pMed = pwr.getMedicationName();
            if (pMed == null) continue;

            // Match by medicine name (case-insensitive)
            if (medName.equalsIgnoreCase(pMed.trim())) {
                String current = pwr.getStatus();
                if (current == null || current.trim().isEmpty()
                        || current.equalsIgnoreCase("Pending")
                        || current.equalsIgnoreCase("Ordered from Supplier")) {

                    pwr.setStatus("Supplier Completed");
                }
            }
        }
    }
}


    

public void sendToLogistics(SupplierWorkRequest swr) {
    
    
    TransportationWorkRequest twr = new TransportationWorkRequest();

    twr.setSender(acc);
    if (acc.getEmp() != null) {
        twr.setSenderName(acc.getEmp().getEName());
    }

    twr.setStatus("Pending");

    String hospitalName = resolveHospitalNameForSender(swr.getSender());
        twr.setHospitalName(hospitalName);
    

    twr.setEquipmentinfo(swr.getMedicationName() + " x " + swr.getQuantity());

    twr.setUrgency("MEDICINE DELIVERY");

    twr.setMessage("Deliver medicines to hospital");

    Organization logisticsOrg = null;

    for (Network network : eco.getNetworks()) {
        for (EnterPrise ent : network.getDirectoEnterpri().getEnterpList()) {
            for (Organization org : ent.getOrgaDirectory().getOrganizations()) {
                if (org instanceof Organization_Transport) {  
                    logisticsOrg = org;
                    break;
                }
            }
            if (logisticsOrg != null) break;
        }
        if (logisticsOrg != null) break;
    }

    if (logisticsOrg != null) {
        logisticsOrg.getWQ().getWorkRequestList().add(twr);
        acc.getWorkQueue().getWorkRequestList().add(twr);
        System.out.println("TransportationWorkRequest created and added to Logistics queue.");
    } else {
        System.out.println("No Transportation Organization found – cannot create transport request.");
    }
    
    
}

private String resolveHospitalNameForSender(Account originalSender) {
    if (originalSender == null || eco == null) {
        return "Unknown Hospital";
    }

    for (Network network : eco.getNetworks()) {
        if (network.getDirectoEnterpri() == null) continue;

        for (EnterPrise ent : network.getDirectoEnterpri().getEnterpList()) {
            if (ent.getOrgaDirectory() == null) continue;

            for (Organization o : ent.getOrgaDirectory().getOrganizations()) {
                if (o.getUserAccDir() == null) continue;

                if (o.getUserAccDir().getAccountList().contains(originalSender)) {
                    return ent.getOrgName();     
                }
            }
        }
    }
    return "Unknown Hospital";
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnPro = new javax.swing.JButton();
        btnRef = new javax.swing.JButton();
        lblHeader = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        tblSup = new javax.swing.JTable();
        btnAssign = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(131, 175, 204));

        btnPro.setBackground(new java.awt.Color(227, 254, 227));
        btnPro.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        btnPro.setText("Process");
        btnPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProActionPerformed(evt);
            }
        });

        btnRef.setBackground(new java.awt.Color(227, 254, 227));
        btnRef.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        btnRef.setText("Refresh");
        btnRef.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefActionPerformed(evt);
            }
        });

        lblHeader.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        lblHeader.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHeader.setText("SUPPLIER WORK AREA ");

        tblSup.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medicine Name", "Quantity", "Sender", "Receiver", "Status", "Delivery Time"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblSup);

        btnAssign.setBackground(new java.awt.Color(227, 254, 227));
        btnAssign.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        btnAssign.setText("Assign to me");
        btnAssign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAssignActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/SupplierImage.jpg"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 673, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(58, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAssign, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(86, 86, 86)
                        .addComponent(btnPro, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(btnRef, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 983, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAssign, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRef, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPro, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProActionPerformed

         int clicked = tblSup.getSelectedRow();

    if (clicked < 0) {
        JOptionPane.showMessageDialog(this, "Please select a row!");
        return;
    }

    Object value = tblSup.getValueAt(clicked, 0);
    if (!(value instanceof SupplierWorkRequest)) {
        JOptionPane.showMessageDialog(this,
                "This is a sample/static row and cannot be processed.",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    SupplierWorkRequest sq = (SupplierWorkRequest) value;

    if (sq.getReceiver() == null) {
        JOptionPane.showMessageDialog(this,
                "Please assign this request to a supplier before processing.",
                "Not assigned",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    if (sq.getReceiver() != acc) {
        JOptionPane.showMessageDialog(this,
                "Only the assigned supplier can process this request.\n" +
                "Currently assigned to: " +
                (sq.getReceiver().getEmp() != null
                        ? sq.getReceiver().getEmp().getEName()
                        : sq.getReceiver().getUsrnm()),
                "Not your request",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    String status = sq.getStatus();
    if (status != null &&
        (status.equalsIgnoreCase("Processed")
         || status.equalsIgnoreCase("Completed")
         || status.equalsIgnoreCase("Supplier Completed"))) {

        JOptionPane.showMessageDialog(this,
                "This request has already been processed.",
                "Already processed",
                JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    sq.setStatus("Processed");

    ViewSupplierRequestJPanel mp = new ViewSupplierRequestJPanel(panel, sq);
    panel.add("ManageWorkRequestPanel_Supplier", mp);
    CardLayout l = (CardLayout) panel.getLayout();
    l.next(panel);
    }//GEN-LAST:event_btnProActionPerformed

    private void btnRefActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefActionPerformed

        fillRows();
    }//GEN-LAST:event_btnRefActionPerformed

    private void btnAssignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAssignActionPerformed

        int clicked = tblSup.getSelectedRow();

    if (clicked < 0) {
        JOptionPane.showMessageDialog(this, "Please select a row!");
        return;
    }

    Object value = tblSup.getValueAt(clicked, 0);
    if (!(value instanceof SupplierWorkRequest)) {
        JOptionPane.showMessageDialog(this,
                "This is a sample/static row and cannot be assigned.",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    SupplierWorkRequest wq = (SupplierWorkRequest) value;

    if (wq.getReceiver() != null && wq.getReceiver() != acc) {
        JOptionPane.showMessageDialog(this,
                "This request is already assigned to: " +
                        (wq.getReceiver().getEmp() != null
                                ? wq.getReceiver().getEmp().getEName()
                                : wq.getReceiver().getUsrnm()),
                "Already assigned",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    if (wq.getReceiver() == acc) {
        JOptionPane.showMessageDialog(this,
                "This request is already assigned to you.",
                "Info",
                JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    String status = wq.getStatus();
    if (status != null &&
        (status.equalsIgnoreCase("Processed")
         || status.equalsIgnoreCase("Completed")
         || status.equalsIgnoreCase("Supplier Completed"))) {

        JOptionPane.showMessageDialog(this,
                "This request has already been processed/completed and cannot be reassigned.",
                "Not allowed",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    wq.setReceiver(acc);
    wq.setStatus("Assigned");
    fillRows();
    }//GEN-LAST:event_btnAssignActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAssign;
    private javax.swing.JButton btnPro;
    private javax.swing.JButton btnRef;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tblSup;
    // End of variables declaration//GEN-END:variables
}
