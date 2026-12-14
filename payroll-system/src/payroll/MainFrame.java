package payroll;

import java.io.*;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import javax.swing.UIManager;

public class MainFrame extends javax.swing.JFrame {

    public MainFrame() {
        initComponents();
        //bhv
        txtOutput.setEditable(false);
        btnUpdate.setEnabled(false);
        btnSave.setEnabled(true);
        comboMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
            "--Select Month--", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"
        }));

    }

    //Methods: Implement user-defined methods in the GUI-related class(es). 
    private boolean validateForm() {

        if (txtStaffID.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Staff ID must be filled");
            return false;
        }
        if (txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name must be filled");
            return false;
        }
        if (txtIcNum.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "IC Number must be filled");
            return false;
        }
        if (txtBankAcc.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Bank Account Number must be filled");
            return false;
        }
        if (txtYear.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Year must be filled");
            return false;
        }
        if (comboMonth.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please select a valid month");
            return false;
        }
        if (txtCarSales.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Total Car Sales must be filled");
            return false;
        }
        try {
            double carSales = Double.parseDouble(txtCarSales.getText().trim());
            if (carSales < 0) {
                JOptionPane.showMessageDialog(this, "Total Car Sales cannot be negative");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Total Car Sales must be a valid number");
            return false;
        }

        if (txtNumCarSold.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Number of Cars Sold must be filled");
            return false;
        }
        try {
            int numCars = Integer.parseInt(txtNumCarSold.getText().trim());
            if (numCars < 0) {
                JOptionPane.showMessageDialog(this, "Number of Cars Sold cannot be negative");
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Number of Cars Sold must be a valid whole number");
            return false;
        }

        return true;

    }

    public SalesmanInfo parseSalesman() throws NumberFormatException {

        String staffId = txtStaffID.getText().trim();
        String name = txtName.getText().trim();
        String ic = txtIcNum.getText().trim();
        String bank = txtBankAcc.getText().trim();
        String month = (String) comboMonth.getSelectedItem();
        int year = Integer.parseInt(txtYear.getText().trim());
        double sales = Double.parseDouble(txtCarSales.getText().trim());
        int cars = Integer.parseInt(txtNumCarSold.getText().trim());

        return new SalesmanInfo(staffId, name, ic, bank, month, year, sales, cars);

    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelStaffInfo = new javax.swing.JPanel();
        lblStaffid = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblIC = new javax.swing.JLabel();
        lblBankAcc = new javax.swing.JLabel();
        lblMonth = new javax.swing.JLabel();
        lblYear = new javax.swing.JLabel();
        lblCarSales = new javax.swing.JLabel();
        lblCarSold = new javax.swing.JLabel();
        txtStaffID = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        txtIcNum = new javax.swing.JTextField();
        txtBankAcc = new javax.swing.JTextField();
        txtYear = new javax.swing.JTextField();
        txtCarSales = new javax.swing.JTextField();
        txtNumCarSold = new javax.swing.JTextField();
        comboMonth = new javax.swing.JComboBox<>();
        btnSave = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        panelInformation = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtOutput = new javax.swing.JTextArea();
        btnSearch = new javax.swing.JButton();
        lblSearchStaff = new javax.swing.JLabel();
        txtSearchStaff = new javax.swing.JTextField();
        btnExit = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnGenerateReport = new javax.swing.JButton();
        btnDisplayAll = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Maju Auto Sales Sdn. Bhd Payroll System");
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        panelStaffInfo.setBorder(javax.swing.BorderFactory.createTitledBorder("Insert Salesman Data"));

        lblStaffid.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblStaffid.setText("Staff ID:");

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblName.setText("Full Name:");

        lblIC.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblIC.setText("IC Number:");

        lblBankAcc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblBankAcc.setText("Bank Account:");

        lblMonth.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblMonth.setText("Month:");

        lblYear.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblYear.setText("Year:");

        lblCarSales.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCarSales.setText("Total Car Sales (RM):");

        lblCarSold.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCarSold.setText("Number Of Car Sold:");

        txtStaffID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStaffIDActionPerformed(evt);
            }
        });

        comboMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Select Month --", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December" }));
        comboMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboMonthActionPerformed(evt);
            }
        });

        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSave.setText("Save & Continue");
        btnSave.setName(""); // NOI18N
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelStaffInfoLayout = new javax.swing.GroupLayout(panelStaffInfo);
        panelStaffInfo.setLayout(panelStaffInfoLayout);
        panelStaffInfoLayout.setHorizontalGroup(
            panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelStaffInfoLayout.createSequentialGroup()
                .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(panelStaffInfoLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblName)
                            .addComponent(lblStaffid)
                            .addComponent(lblIC))
                        .addGap(18, 18, 18)
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelStaffInfoLayout.createSequentialGroup()
                                .addGap(0, 3, Short.MAX_VALUE)
                                .addComponent(txtIcNum, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtName)
                            .addComponent(txtStaffID)))
                    .addGroup(panelStaffInfoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblBankAcc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBankAcc, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(103, 103, 103)
                .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelStaffInfoLayout.createSequentialGroup()
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCarSold)
                            .addComponent(lblCarSales))
                        .addGap(18, 18, 18)
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNumCarSold, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCarSales, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelStaffInfoLayout.createSequentialGroup()
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMonth)
                            .addComponent(lblYear))
                        .addGap(18, 18, 18)
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboMonth, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtYear))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelStaffInfoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(241, 241, 241))
        );
        panelStaffInfoLayout.setVerticalGroup(
            panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelStaffInfoLayout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelStaffInfoLayout.createSequentialGroup()
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtStaffID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblStaffid))
                        .addGap(18, 18, 18)
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblName)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelStaffInfoLayout.createSequentialGroup()
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtYear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblYear))
                        .addGap(18, 18, 18)
                        .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMonth)
                            .addComponent(comboMonth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIC)
                    .addComponent(txtIcNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCarSold)
                    .addComponent(txtNumCarSold, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBankAcc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBankAcc)
                    .addComponent(lblCarSales)
                    .addComponent(txtCarSales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(panelStaffInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addComponent(btnSave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        panelInformation.setBorder(javax.swing.BorderFactory.createTitledBorder("Information"));

        txtOutput.setColumns(20);
        txtOutput.setRows(5);
        jScrollPane1.setViewportView(txtOutput);

        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.setName("searchBtn"); // NOI18N
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        lblSearchStaff.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSearchStaff.setText("Search Staff By ID:");

        javax.swing.GroupLayout panelInformationLayout = new javax.swing.GroupLayout(panelInformation);
        panelInformation.setLayout(panelInformationLayout);
        panelInformationLayout.setHorizontalGroup(
            panelInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelInformationLayout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(panelInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 816, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelInformationLayout.createSequentialGroup()
                        .addComponent(lblSearchStaff)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSearchStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 587, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );
        panelInformationLayout.setVerticalGroup(
            panelInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelInformationLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelInformationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSearchStaff)
                    .addComponent(txtSearchStaff, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 297, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );

        btnExit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnExit.setForeground(new java.awt.Color(255, 51, 51));
        btnExit.setText("Exit");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });

        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setText("Delete Salesman Record");
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnGenerateReport.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGenerateReport.setText("Generate Report");
        btnGenerateReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerateReportActionPerformed(evt);
            }
        });

        btnDisplayAll.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDisplayAll.setText("Display All Record");
        btnDisplayAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDisplayAllActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnGenerateReport, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDisplayAll, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelInformation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelStaffInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(panelStaffInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelInformation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGenerateReport, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDisplayAll, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed

        if (!validateForm()) {
            return;
        }

        try (Connection conn = DB.getConnection()) {
            SalesmanInfo s = parseSalesman();

            //save to salesman info DB table
            String insertInfo = "INSERT INTO salesman_info VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement infoStmt = conn.prepareStatement(insertInfo);
            infoStmt.setString(1, s.getStaffId());
            infoStmt.setString(2, s.getName());
            infoStmt.setString(3, s.getIc());
            infoStmt.setString(4, s.getBank());
            infoStmt.setString(5, s.getMonth());
            infoStmt.setInt(6, s.getYear());
            infoStmt.setDouble(7, s.getTotalSales());
            infoStmt.setInt(8, s.getNumCars());
            infoStmt.executeUpdate();

            //calculate payroll
            double body = CalculatePayroll.getBodyCommission(s.getTotalSales());
            double incentive = CalculatePayroll.getIncentiveCommission(s.getNumCars());
            double gross = CalculatePayroll.getGross(body, incentive);
            double tax = CalculatePayroll.getTax(gross);
            double epf = CalculatePayroll.getEPF(gross);
            double net = CalculatePayroll.getNet(gross, tax, epf);

            //save to payroll data DB table
            String insertPayroll = "INSERT INTO payroll_data (staff_id, body_commission, incentive_commission, gross_salary, tax, epf, net_salary) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement payrollStmt = conn.prepareStatement(insertPayroll);
            payrollStmt.setString(1, s.getStaffId());
            payrollStmt.setDouble(2, body);
            payrollStmt.setDouble(3, incentive);
            payrollStmt.setDouble(4, gross);
            payrollStmt.setDouble(5, tax);
            payrollStmt.setDouble(6, epf);
            payrollStmt.setDouble(7, net);
            payrollStmt.executeUpdate();

            //display
            txtOutput.setText("Staff Payroll Data Has Been Saved Successfully!\n"
                    + "===========================================" + "\n"
                    + "Staff ID: " + s.getStaffId() + "\n"
                    + "Full Name: " + s.getName() + "\n"
                    + "Gross Salary: RM " + String.format("%.2f", gross) + "\n"
                    + "Body Commission: RM " + String.format("%.2f", body) + "\n"
                    + "Incentive Commission: RM " + String.format("%.2f", incentive) + "\n"
                    + "Tax: RM " + String.format("%.2f", tax) + "\n"
                    + "EPF: RM " + String.format("%.2f", epf) + "\n"
                    + "Net Salary: RM " + String.format("%.2f", net) + "\n"
                    + "===========================================" + "\n");

            btnUpdate.setEnabled(true);
            btnSave.setEnabled(false);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void txtStaffIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStaffIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtStaffIDActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed

        try (Connection conn = DB.getConnection()) {

            String keyword = txtSearchStaff.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a Staff ID to search");
                return;
            }

            String sql = "SELECT * FROM salesman_info s "
                    + "JOIN payroll_data p ON s.staff_id = p.staff_id "
                    + "WHERE s.staff_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, keyword);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String output = "Staff Payroll Record Found:\n"
                        + "==================================\n"
                        + "Staff ID: " + rs.getString("staff_id") + "\n"
                        + "Name: " + rs.getString("full_name") + "\n"
                        + "IC Number: " + rs.getString("ic_number") + "\n"
                        + "Bank Account: " + rs.getString("bank_account") + "\n"
                        + "Month/Year: " + rs.getString("month") + " " + rs.getInt("year") + "\n"
                        + "Total Car Sales: RM " + String.format("%.2f", rs.getDouble("total_car_price")) + "\n"
                        + "Number of Cars Sold: " + rs.getInt("num_cars") + "\n"
                        + "<---------------[ Payroll Information ]--------------->\n"
                        + "Body Commission: RM " + String.format("%.2f", rs.getDouble("body_commission")) + "\n"
                        + "Incentive Commission: RM " + String.format("%.2f", rs.getDouble("incentive_commission")) + "\n"
                        + "Gross Salary: RM " + String.format("%.2f", rs.getDouble("gross_salary")) + "\n"
                        + "Tax Deducted: RM " + String.format("%.2f", rs.getDouble("tax")) + "\n"
                        + "EPF Deducted: RM " + String.format("%.2f", rs.getDouble("epf")) + "\n"
                        + "==================================" + "\n"
                        + "Net Salary: RM " + String.format("%.2f", rs.getDouble("net_salary")) + "\n"
                        + "==================================";

                txtOutput.setText(output);

                txtStaffID.setText(rs.getString("staff_id"));
                txtName.setText(rs.getString("full_name"));
                txtIcNum.setText(rs.getString("ic_number"));
                txtBankAcc.setText(rs.getString("bank_account"));
                txtYear.setText(rs.getString("year"));
                txtNumCarSold.setText(rs.getString("num_cars"));
                txtCarSales.setText(rs.getString("total_car_price"));
                comboMonth.setSelectedItem(rs.getString("month"));

                btnDelete.setEnabled(true);
                btnUpdate.setEnabled(true);
                btnSave.setEnabled(false);

            } else {

                txtOutput.setText("No data found for Staff ID: " + keyword);
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this, "SQL Connection Erorr: " + e.getMessage());
            e.printStackTrace();

        }
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        txtStaffID.setText("");
        txtName.setText("");
        txtIcNum.setText("");
        txtBankAcc.setText("");
        txtYear.setText("");
        txtCarSales.setText("");
        txtNumCarSold.setText("");
        txtSearchStaff.setText("");
        comboMonth.setSelectedIndex(0);
        txtOutput.setText("");
        btnDelete.setEnabled(false);
        btnUpdate.setEnabled(false);
        btnSave.setEnabled(true);
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
        
        int confirm = JOptionPane.showConfirmDialog(this,"Are you sure you want to exit the application?","Confirm Exit",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_btnExitActionPerformed

    private void comboMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboMonthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboMonthActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        
         String input = txtSearchStaff.getText().trim();

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill the ID field to delete staff.");
                return;
            }

            int searchID;

            try {
                searchID = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Staff ID must be a number.");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete staff ID: " + searchID + "?","Confirm Deletion",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            try (Connection con = DB.getConnection()) {

                //check if staff id exist
                String checkSql = "SELECT staff_id FROM salesman_info WHERE staff_id = ?";
                PreparedStatement checkStmt = con.prepareStatement(checkSql);
                checkStmt.setInt(1, searchID);
                ResultSet rs = checkStmt.executeQuery();

                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this, "Staff ID not found in the database.");
                    btnDelete.setEnabled(false);
                    return;
                }

                //deletion, use prepared statement to prevent SQL injection
                String deletePayroll = "DELETE FROM payroll_data WHERE staff_id = ?";
                String deleteSalesman = "DELETE FROM salesman_info WHERE staff_id = ?";

                //PS not sending plain, SQL queries
                PreparedStatement deletePayrollStmt = con.prepareStatement(deletePayroll);
                deletePayrollStmt.setInt(1, searchID);
                deletePayrollStmt.executeUpdate();

                PreparedStatement deleteSalesmanStmt = con.prepareStatement(deleteSalesman);
                deleteSalesmanStmt.setInt(1, searchID);
                deleteSalesmanStmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Staff data successfully deleted.");

                txtOutput.setText("");
                txtStaffID.setText("");
                txtName.setText("");
                txtIcNum.setText("");
                txtBankAcc.setText("");
                txtYear.setText("");
                txtNumCarSold.setText("");
                txtCarSales.setText("");
                txtSearchStaff.setText("");
                comboMonth.setSelectedIndex(0);

                btnDelete.setEnabled(false);
                btnUpdate.setEnabled(false);
                btnSave.setEnabled(true);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "SQL Connection Error: " + e.getMessage());
                e.printStackTrace();
            }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnGenerateReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateReportActionPerformed
        try (Connection con = DB.getConnection()) {
            Comparator<SalesmanInfo> comp = (p1, p2) -> Double.compare(p2.getTotalSales(), p1.getTotalSales());
            Set<SalesmanInfo> s = new TreeSet<>(comp);
            String sql = "SELECT * FROM salesman_info ";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                s.add(new SalesmanInfo(
                        rs.getString("staff_id"),
                        rs.getString("full_name"),
                        rs.getString("ic_number"),
                        rs.getString("bank_account"),
                        rs.getString("month"),
                        rs.getInt("year"),
                        rs.getDouble("total_car_price"),
                        rs.getInt("num_cars")));
            }

            /*FileWriter fw = new FileWriter("Salesman Data Report.txt");
            PrintWriter pw = new PrintWriter(fw);
            for(SalesmanInfo si : s){
                pw.print(si.getStaffId()+" "+si.getName()+" "+si.getIc()+" "+si.getBank()+
                        " "+si.getMonth()+" "+si.getYear()+" "+si.getTotalSales()+" "+si.getNumCars());
            } pw.close();
            fw.close() */
            try (PrintWriter pw = new PrintWriter(new FileWriter("Salesman Data Report.txt"))) {
                pw.println("=================================================================\n"
                        + "\t\tMaju Auto Sales Sdn. Bhd.\n"
                        + "\t\tMonthly Sales Report (June)\n"
                        + "=================================================================\n\n"
                        + "Report Type: Sorted by Total Sales Amount (High to Low)\n\n"
                        + "+---------------------------------------------------------------+\n"
                        + "| ID |\t Salesman Name \t\t| Cars Sold \t| Total Sales(RM)       |\n"
                        + "+---------------------------------------------------------------+");
                for (SalesmanInfo si : s) {
                    pw.println("|  " + si.getStaffId() + " | " + si.getName() + "\t\t|\t"
                            + si.getNumCars() + "\t|\t" + String.format("%.2f", si.getTotalSales()) + "\t|");
                }
            }
            JOptionPane.showMessageDialog(this, "Report Generated, Open Your Text File To See The Latest Report.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "IO Error: " + e.getMessage());
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnGenerateReportActionPerformed

    private void btnDisplayAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDisplayAllActionPerformed
        try (Connection con = DB.getConnection()) {
            Set<SalesmanInfo> s = new TreeSet<>((p1, p2) -> p1.getStaffId().compareTo(p2.getStaffId()));
            String sql = "SELECT * FROM salesman_info ";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                s.add(new SalesmanInfo(
                        rs.getString("staff_id"),
                        rs.getString("full_name"),
                        rs.getString("ic_number"),
                        rs.getString("bank_account"),
                        rs.getString("month"),
                        rs.getInt("year"),
                        rs.getDouble("total_car_price"),
                        rs.getInt("num_cars")));
            }
            if (s.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No record found");
            }
            txtOutput.setText("=======================================================================================================\n"
                    + "No \tSalesman Name\tIC\tMonth\tYear\tCars Sold \tTotal Sales(RM)       \n"
                    + "=======================================================================================================\n");
            for (SalesmanInfo si : s) {
                txtOutput.append(si.getStaffId() + "\t" + si.getName() + "\t" + si.getIc() + "\t" + si.getMonth() + "\t" + si.getYear() + "\t"
                        + si.getNumCars() + "\t" + String.format("%.2f", si.getTotalSales()) + "\n");
            }
            txtOutput.append("=======================================================================================================\n\n");
            
            txtStaffID.setText("");
            txtName.setText("");
            txtIcNum.setText("");
            txtBankAcc.setText("");
            txtYear.setText("");
            txtCarSales.setText("");
            txtNumCarSold.setText("");
            txtSearchStaff.setText("");
            comboMonth.setSelectedIndex(0);

            btnUpdate.setEnabled(false);
            btnSave.setEnabled(true);
            btnDelete.setEnabled(false);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "SQL Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnDisplayAllActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        try (Connection conn = DB.getConnection()) {

            String updateSql = "UPDATE salesman_info SET full_name = ?, ic_number = ?, bank_account = ?, month = ?, year = ?, total_car_price = ?, num_cars = ? WHERE staff_id = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setString(1, txtName.getText().trim());
            updateStmt.setString(2, txtIcNum.getText().trim());
            updateStmt.setString(3, txtBankAcc.getText().trim());
            updateStmt.setString(4, comboMonth.getSelectedItem().toString());
            updateStmt.setInt(5, Integer.parseInt(txtYear.getText().trim()));
            updateStmt.setDouble(6, Double.parseDouble(txtCarSales.getText().trim()));
            updateStmt.setInt(7, Integer.parseInt(txtNumCarSold.getText().trim()));
            updateStmt.setString(8, txtStaffID.getText().trim());

            int rows = updateStmt.executeUpdate();

            //successfull update
            if (rows > 0) {

                //read traced data
                double totalSales = Double.parseDouble(txtCarSales.getText().trim());
                int numCars = Integer.parseInt(txtNumCarSold.getText().trim());

                //recalculate 
                double body = CalculatePayroll.getBodyCommission(totalSales);
                double incentive = CalculatePayroll.getIncentiveCommission(numCars);
                double gross = CalculatePayroll.getGross(body, incentive);
                double tax = CalculatePayroll.getTax(gross);
                double epf = CalculatePayroll.getEPF(gross);
                double net = CalculatePayroll.getNet(gross, tax, epf);

                //insert new data into == id
                String updatePayrollSql = "UPDATE payroll_data SET body_commission = ?, incentive_commission = ?, gross_salary = ?, tax = ?, epf = ?, net_salary = ? WHERE staff_id = ?";
                PreparedStatement payrollStmt = conn.prepareStatement(updatePayrollSql);
                payrollStmt.setDouble(1, body);
                payrollStmt.setDouble(2, incentive);
                payrollStmt.setDouble(3, gross);
                payrollStmt.setDouble(4, tax);
                payrollStmt.setDouble(5, epf);
                payrollStmt.setDouble(6, net);
                payrollStmt.setString(7, txtStaffID.getText().trim());
                payrollStmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record updated successfully.");

                btnUpdate.setEnabled(false);
                btnSave.setEnabled(true);
                
                //redisplay updated data
                String query = "SELECT * FROM salesman_info s JOIN payroll_data p ON s.staff_id = p.staff_id WHERE s.staff_id = ?";
                PreparedStatement queryStmt = conn.prepareStatement(query);
                queryStmt.setString(1, txtStaffID.getText().trim());
                
                ResultSet rs = queryStmt.executeQuery();

                //check if contain data
                if (rs.next()) {
                    String output = "Updated Staff Payroll Record:\n"
                            + "==================================\n"
                            + "Staff ID: " + rs.getString("staff_id") + "\n"
                            + "Name: " + rs.getString("full_name") + "\n"
                            + "IC Number: " + rs.getString("ic_number") + "\n"
                            + "Bank Account: " + rs.getString("bank_account") + "\n"
                            + "Month/Year: " + rs.getString("month") + " " + rs.getInt("year") + "\n"
                            + "Total Car Sales: RM " + String.format("%.2f", rs.getDouble("total_car_price")) + "\n"
                            + "Number of Cars Sold: " + rs.getInt("num_cars") + "\n"
                            + "<---------------[ Payroll Information ]--------------->\n"
                            + "Body Commission: RM " + String.format("%.2f", rs.getDouble("body_commission")) + "\n"
                            + "Incentive Commission: RM " + String.format("%.2f", rs.getDouble("incentive_commission")) + "\n"
                            + "Gross Salary: RM " + String.format("%.2f", rs.getDouble("gross_salary")) + "\n"
                            + "Tax Deducted: RM " + String.format("%.2f", rs.getDouble("tax")) + "\n"
                            + "EPF Deducted: RM " + String.format("%.2f", rs.getDouble("epf")) + "\n"
                            + "==================================\n"
                            + "Net Salary: RM " + String.format("%.2f", rs.getDouble("net_salary")) + "\n"
                            + "==================================";

                    txtOutput.setText(output);

                    txtStaffID.setText("");
                    txtName.setText("");
                    txtIcNum.setText("");
                    txtBankAcc.setText("");
                    txtYear.setText("");
                    txtCarSales.setText("");
                    txtNumCarSold.setText("");
                    txtSearchStaff.setText("");
                    comboMonth.setSelectedIndex(0);

                    btnUpdate.setEnabled(false);
                    btnSave.setEnabled(true);
                    btnDelete.setEnabled(false);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Update failed.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating data: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    public static void main(String args[]) {

        //using nimbus theme
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Nimbus theme not available, try using default theme");
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDisplayAll;
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnGenerateReport;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> comboMonth;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBankAcc;
    private javax.swing.JLabel lblCarSales;
    private javax.swing.JLabel lblCarSold;
    private javax.swing.JLabel lblIC;
    private javax.swing.JLabel lblMonth;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblSearchStaff;
    private javax.swing.JLabel lblStaffid;
    private javax.swing.JLabel lblYear;
    private javax.swing.JPanel panelInformation;
    private javax.swing.JPanel panelStaffInfo;
    private javax.swing.JTextField txtBankAcc;
    private javax.swing.JTextField txtCarSales;
    private javax.swing.JTextField txtIcNum;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNumCarSold;
    private javax.swing.JTextArea txtOutput;
    private javax.swing.JTextField txtSearchStaff;
    private javax.swing.JTextField txtStaffID;
    private javax.swing.JTextField txtYear;
    // End of variables declaration//GEN-END:variables
}
