package gui.page.thongke;

import controller.KhachHangController;
import controller.NhanVienController;
import controller.ThongKeController;
import controller.ThuocController;
import entities.ThongKe;
import gui.barchart.ModelChart;
import gui.card.ModelCard;
import gui.card.icon.GoogleMaterialDesignIcons;
import gui.card.icon.IconFontSwing;
import gui.polarAreaChart.ModelPolarAreaChart;
import java.awt.Color;
import java.util.List;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import utils.Formatter;
import utils.TableSorter;

/**
 *
 * @author lexua
 */
public class ThongKeTongQuanPage extends javax.swing.JPanel {

    private final List<ThongKe> listTK = new ThongKeController().getStatistic7DaysAgo();

    private DefaultTableModel modal;

    public ThongKeTongQuanPage() {
        initComponents();
        initChart();
        initHeader();
        tableLayout();
    }

    private void initHeader() {
        int tongThuoc = new ThuocController().getSoLuongThuoc();
//        txtTongThuoc.setText(String.valueOf(tongThuoc));
//
        int tongKH = new KhachHangController().getSoLuongKH();
//        txtTongKhachHang.setText(String.valueOf(tongKH));
//
        int tongNV = new NhanVienController().getSoLuongNV();
//        txtTongNhanVien.setText(String.valueOf(tongNV));

        try {
            IconFontSwing.register(GoogleMaterialDesignIcons.getIconFont());
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error loading Material Icons font", e);
        }
        Icon icon1 = IconFontSwing.buildIcon(GoogleMaterialDesignIcons.PEOPLE, 60, new Color(255, 255, 255, 100), new Color(255, 255, 255, 100));
        card1.setData(new ModelCard("Tổng số thuốc trong kho", String.valueOf(tongThuoc), icon1));
        Icon icon2 = IconFontSwing.buildIcon(GoogleMaterialDesignIcons.MONETIZATION_ON, 60, new Color(255, 255, 255, 100), new Color(255, 255, 255, 100));
        card2.setData(new ModelCard("Tổng số khách hàng", String.valueOf(tongKH), icon2));
        Icon icon3 = IconFontSwing.buildIcon(GoogleMaterialDesignIcons.SHOPPING_BASKET, 60, new Color(255, 255, 255, 100), new Color(255, 255, 255, 100));
        card3.setData(new ModelCard("Tổng số hóa đơn", String.valueOf(tongNV), icon3));

    }

    private void initChart() {
        lblChart.setText("thống kê doanh thu 7 ngày gần nhất".toUpperCase());

        chart1.addLegend("Doanh thu", new Color(135, 189, 245));
        chart1.addLegend("Chi phí", new Color(245, 189, 135));
        chart1.addLegend("Lợi nhuận", new Color(139, 225, 196));

        loadDataChart();
        loadDataPolarAreaChart();

        chart1.start();
        polarAreaChart1.start();
    }

    public void loadDataChart() {
        for (ThongKe e : listTK) {
            chart1.addData(new ModelChart(Formatter.FormatDate(e.getThoiGian()), new double[]{e.getDoanhThu(), e.getChiPhi(), e.getLoiNhuan()}));
        }
    }

    public void loadDataPolarAreaChart() {
        double chiPhi = 0;
        double loiNhuan = 0;
        for (ThongKe e : listTK) {
            chiPhi += e.getChiPhi();
            loiNhuan += e.getLoiNhuan();
        }
        polarAreaChart1.addItem(new ModelPolarAreaChart(new Color(245, 189, 135), "Chi phí", chiPhi));
        polarAreaChart1.addItem(new ModelPolarAreaChart(new Color(139, 225, 196), "Lợi nhuận", loiNhuan));
    }

    private void tableLayout() {
        String[] header = new String[]{"STT", "Thời gian", "Doanh thu", "Chi phí", "Lợi nhuận"};
        modal = new DefaultTableModel();
        modal.setColumnIdentifiers(header);
        table.setModel(modal);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        table.setDefaultRenderer(Object.class, centerRenderer);
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(0).setPreferredWidth(30);

        loadTable(listTK);
        sortTable();
    }

    private void sortTable() {
        table.setAutoCreateRowSorter(true);
        TableSorter.configureTableColumnSorter(table, 0, TableSorter.STRING_COMPARATOR);
    }

    public void loadTable(List<ThongKe> list) {
        modal.setRowCount(0);
        int stt = 1;
        for (ThongKe e : list) {
            modal.addRow(new Object[]{
                stt, Formatter.FormatDate(e.getThoiGian()), Formatter.FormatVND(e.getDoanhThu()), Formatter.FormatVND(e.getChiPhi()), Formatter.FormatVND(e.getLoiNhuan())
            });
            stt++;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        card1 = new gui.card.Card();
        card2 = new gui.card.Card();
        card3 = new gui.card.Card();
        jPanel1 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        lblChart = new javax.swing.JLabel();
        chart1 = new gui.barchart.Chart();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        polarAreaChart1 = new gui.polarAreaChart.PolarAreaChart();

        setBackground(new java.awt.Color(230, 245, 245));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(230, 245, 245), 6, true));
        setMinimumSize(new java.awt.Dimension(1130, 800));
        setPreferredSize(new java.awt.Dimension(1130, 800));
        setLayout(new java.awt.BorderLayout(0, 6));

        jPanel2.setBackground(new java.awt.Color(230, 245, 245));
        jPanel2.setPreferredSize(new java.awt.Dimension(100, 110));
        jPanel2.setLayout(new java.awt.GridLayout(1, 0, 20, 0));
        jPanel2.add(card1);

        card2.setBackground(new java.awt.Color(255, 51, 51));
        jPanel2.add(card2);

        card3.setBackground(new java.awt.Color(255, 153, 0));
        jPanel2.add(card3);

        add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(1188, 30));
        jPanel5.setLayout(new java.awt.BorderLayout());

        lblChart.setFont(new java.awt.Font("Roboto", 1, 16)); // NOI18N
        lblChart.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblChart.setText("Thống kê");
        lblChart.setPreferredSize(new java.awt.Dimension(37, 30));
        jPanel5.add(lblChart, java.awt.BorderLayout.PAGE_START);

        jPanel1.add(jPanel5, java.awt.BorderLayout.PAGE_START);
        jPanel1.add(chart1, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.CENTER);

        jPanel4.setBackground(new java.awt.Color(230, 245, 245));
        jPanel4.setPreferredSize(new java.awt.Dimension(100, 280));

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã", "Họ tên", "Số điện thoại", "Giới tính", "Năm sinh", "Ngày vào làm"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setFocusable(false);
        table.setRowHeight(40);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        table.setShowHorizontalLines(true);
        jScrollPane1.setViewportView(table);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 818, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(polarAreaChart1, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(polarAreaChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
        );

        add(jPanel4, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private gui.card.Card card1;
    private gui.card.Card card2;
    private gui.card.Card card3;
    private gui.barchart.Chart chart1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblChart;
    private gui.polarAreaChart.PolarAreaChart polarAreaChart1;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
