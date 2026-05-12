package gui.page.thongke;

import controller.ThongKeController;
import entities.ThongKeTheoNam;
import gui.barchart.ModelChart;
import gui.polarAreaChart.ModelPolarAreaChart;
import java.awt.Color;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import utils.MessageDialog;
import utils.Validation;

/**
 *
 * @author lexua
 */
public class ThongKeDoanhThuTheoNamPage extends javax.swing.JPanel {

    private final int currentYear = LocalDate.now().getYear();
    private List<ThongKeTheoNam> listTK = new ThongKeController().getStatisticFromYearToYear(currentYear - 5, currentYear);

    private DefaultTableModel modal;

    public ThongKeDoanhThuTheoNamPage() {
        initComponents();
        chartLayout();
//        tableLayout();
        loadDataset();
    }

    private void chartLayout() {
        txtFromYear.setValue(currentYear - 5);
        txtToYear.setValue(currentYear);
        
        chart.addLegend("Doanh thu", new Color(135, 189, 245));
        chart.addLegend("Chi phí", new Color(245, 189, 135));
        chart.addLegend("Lợi nhuận", new Color(139, 225, 196));
        chart.start();
        
        chart1.addLegend("Số lượng thuốc", new Color(255, 142, 142));
        chart1.start();

        polarAreaChart1.start();
    }

    private void loadChart() {
        for (ThongKeTheoNam e : listTK) {
            chart.addData(new ModelChart("Năm " + e.getNam(), new double[]{e.getDoanhThu(), e.getChiPhi(), e.getLoiNhuan()}));
            chart1.addData(new ModelChart("Năm " + e.getNam(), new double[]{e.getSoLuong()}));
        }
    }
    
    public void loadDataPolarAreaChart() {
        double chiPhi = 0;
        double loiNhuan = 0;
        for (ThongKeTheoNam e : listTK) {
            chiPhi += e.getChiPhi();
            loiNhuan += e.getLoiNhuan();
        }
        polarAreaChart1.addItem(new ModelPolarAreaChart(new Color(245, 189, 135), "Chi phí", chiPhi));
        polarAreaChart1.addItem(new ModelPolarAreaChart(new Color(139, 225, 196), "Lợi nhuận", loiNhuan));
    }

//    private void tableLayout() {
//        String[] header = new String[]{"Năm", "Doanh thu", "Chi phí", "Lợi nhuận"};
//        modal = new DefaultTableModel();
//        modal.setColumnIdentifiers(header);
//        table.setModel(modal);
//
//        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
//        table.setDefaultRenderer(Object.class, centerRenderer);
//        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
//        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
//        table.getColumnModel().getColumn(0).setPreferredWidth(30);
//
//        sortTable();
//    }

//    private void sortTable() {
//        table.setAutoCreateRowSorter(true);
//        TableSorter.configureTableColumnSorter(table, 0, TableSorter.STRING_COMPARATOR);
//    }

//    private void loadTable() {
//        modal.setRowCount(0);
//        for (ThongKeTheoNam e : listTK) {
//            modal.addRow(new Object[]{
//                e.getNam() + "", Formatter.FormatVND(e.getDoanhThu()), Formatter.FormatVND(e.getChiPhi()), Formatter.FormatVND(e.getLoiNhuan())
//            });
//        }
//    }

    private void loadDataset() {
        chart.clear();
        chart1.clear();
        loadChart();
//        loadTable();
        chart.start();
        chart1.start();
        
        polarAreaChart1.clear();
        loadDataPolarAreaChart();
        polarAreaChart1.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        chart = new gui.barchart.Chart();
        jPanel5 = new javax.swing.JPanel();
        lblChart = new javax.swing.JLabel();
        txtFromYear = new com.toedter.components.JSpinField();
        lblChart1 = new javax.swing.JLabel();
        txtToYear = new com.toedter.components.JSpinField();
        btnStatistic = new javax.swing.JButton();
        btnReload = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        chart1 = new gui.barchart.Chart();
        jPanel4 = new javax.swing.JPanel();
        polarAreaChart1 = new gui.polarAreaChart.PolarAreaChart();

        setBackground(new java.awt.Color(230, 245, 245));
        setMinimumSize(new java.awt.Dimension(1130, 800));
        setPreferredSize(new java.awt.Dimension(1130, 800));
        setLayout(new java.awt.BorderLayout(0, 6));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 6, 6, 6));
        jPanel1.setLayout(new java.awt.BorderLayout(4, 4));
        jPanel1.add(chart, java.awt.BorderLayout.CENTER);

        jPanel5.setBackground(new java.awt.Color(247, 247, 247));
        jPanel5.setPreferredSize(new java.awt.Dimension(1188, 30));
        jPanel5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 8, 0));

        lblChart.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblChart.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblChart.setText("Từ năm");
        lblChart.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblChart.setPreferredSize(new java.awt.Dimension(60, 30));
        jPanel5.add(lblChart);

        txtFromYear.setPreferredSize(new java.awt.Dimension(80, 26));
        jPanel5.add(txtFromYear);

        lblChart1.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblChart1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblChart1.setText("Đến năm");
        lblChart1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblChart1.setPreferredSize(new java.awt.Dimension(60, 30));
        jPanel5.add(lblChart1);

        txtToYear.setPreferredSize(new java.awt.Dimension(80, 26));
        jPanel5.add(txtToYear);

        btnStatistic.setBackground(new java.awt.Color(51, 153, 255));
        btnStatistic.setForeground(new java.awt.Color(204, 255, 255));
        btnStatistic.setText("Thống kê");
        btnStatistic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStatisticActionPerformed(evt);
            }
        });
        jPanel5.add(btnStatistic);

        btnReload.setText("Làm mới");
        btnReload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReloadActionPerformed(evt);
            }
        });
        jPanel5.add(btnReload);

        jPanel1.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true), "Số lượng thuốc đã bán", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(chart1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(chart1, javax.swing.GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE)
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true), "Cơ cấu tài chính ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(polarAreaChart1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(polarAreaChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_END);

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private boolean isValidFilterFields() {
        if (Validation.isEmpty(String.valueOf(txtFromYear.getValue()))) {
            MessageDialog.warring(this, "Không được để trống!");
//            Validation.resetTextfield(txtFromYear);
            return false;
        }
        if (Validation.isEmpty(String.valueOf(txtFromYear.getValue()))) {
            MessageDialog.warring(this, "Không được để trống!");
//            Validation.resetTextfield(txtToYear);
            return false;
        }

        int fromYear = txtFromYear.getValue();
        int toYear = txtToYear.getValue();

        try {
            if (fromYear <= 1900 || fromYear > currentYear
                    && toYear <= 1900 || toYear > currentYear) {
                MessageDialog.warring(this, "Số năm phải từ 1900 đến " + currentYear);
                return false;
            }
            if (toYear < fromYear) {
                MessageDialog.warring(this, "Số năm kết thúc phải >= năm bắt đầu!");
//                Validation.selectAllTextfield(txtToYear);
                return false;
            }
//            if (toYear - fromYear >= 10) {
//                MessageDialog.warring(this, "Số năm thông kê không lớn hơn 10");
////                Validation.selectAllTextfield(txtFromYear);
//                return false;
//            }
        } catch (NumberFormatException e) {
            MessageDialog.warring(this, "Số không hợp lệ!");
//            Validation.resetTextfield(textField);
            return false;
        }

        return true;
    }

    private void btnStatisticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatisticActionPerformed
        if (isValidFilterFields()) {
            int fromYear = txtFromYear.getValue();
            int toYear = txtToYear.getValue();

            listTK = new ThongKeController().getStatisticFromYearToYear(fromYear, toYear);
            loadDataset();
        }
    }//GEN-LAST:event_btnStatisticActionPerformed

    private void btnReloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReloadActionPerformed
        txtFromYear.setValue(currentYear - 5);
        txtToYear.setValue(currentYear);

        listTK = new ThongKeController().getStatisticFromYearToYear(currentYear - 5, currentYear);
        loadDataset();
    }//GEN-LAST:event_btnReloadActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReload;
    private javax.swing.JButton btnStatistic;
    private gui.barchart.Chart chart;
    private gui.barchart.Chart chart1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JLabel lblChart;
    private javax.swing.JLabel lblChart1;
    private gui.polarAreaChart.PolarAreaChart polarAreaChart1;
    private com.toedter.components.JSpinField txtFromYear;
    private com.toedter.components.JSpinField txtToYear;
    // End of variables declaration//GEN-END:variables
}
