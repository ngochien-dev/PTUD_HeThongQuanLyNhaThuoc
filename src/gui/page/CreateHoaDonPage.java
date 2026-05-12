package gui.page;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import controller.ChiTietHoaDonController;
import controller.HoaDonController;
import controller.KhachHangController;
import controller.ThuocController;
import dao.KhuyenMaiDAO;
import entities.BillGenerator;
import entities.ChiTietHoaDon;
import entities.HoaDon;
import entities.KhachHang;
import entities.KhuyenMai;
import entities.KhuyenMai.TinhTrangKM;
import entities.NhanVien;
import entities.TaiKhoan;
import entities.Thuoc;
import gui.MainLayout;
import gui.dialog.CreateKhachHangDialog;
import gui.dialog.DetailThuocDialog;
import gui.dialog.KhuyenMaiSelectionDialog;
import java.awt.Frame;
import java.awt.Window;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import utils.Formatter;
import utils.MessageDialog;
import utils.TableSorter;
import utils.Validation;
import utils.WritePDF;

/**
 *
 * @author ngochien
 */
public class CreateHoaDonPage extends javax.swing.JPanel {

    private final ThuocController THUOC_CON = new ThuocController();
    private final HoaDonController HD_CON = new HoaDonController();
    private final ChiTietHoaDonController CTHD_CON = new ChiTietHoaDonController();
    private List<Thuoc> listThuoc = THUOC_CON.getAllList();

    private List<ChiTietHoaDon> listCTHD = new ArrayList<>();
    private MainLayout main;
    private TaiKhoan tk;
    private DefaultTableModel modal;
    private DefaultTableModel modalCart;
    private KhachHang selectedCustomer;
    private KhachHang khachHang;
    private List<KhuyenMai> danhSachKhuyenMai;
    private KhuyenMaiSelectionDialog dialog;
    private KhuyenMaiDAO KM_DAO;

    public CreateHoaDonPage() {
        initComponents();
        pruductLayout();
        billLayout();
        tableThuocLayout();
        tableCartLayout();
        KM_DAO = new KhuyenMaiDAO();
    }

    public CreateHoaDonPage(MainLayout main, TaiKhoan tk) {
        this.main = main;
        this.tk = tk;
        initComponents();
        pruductLayout();
        billLayout();
        tableThuocLayout();
        tableCartLayout();
        KM_DAO = new KhuyenMaiDAO();
    }

    public KhachHang getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHang khachHang) {
        this.khachHang = khachHang;
    }

    public List<KhuyenMai> getDanhSachKhuyenMai() {
        if (KM_DAO == null) {
//            System.out.println("KM_DAO is null, initializing...");
            KM_DAO = new KhuyenMaiDAO();  // Khởi tạo đối tượng KM_DAO nếu chưa khởi tạo
        }
        return KM_DAO.selectAll();
    }

    public void setDanhSachKhuyenMai(List<KhuyenMai> danhSachKhuyenMai) {
        this.danhSachKhuyenMai = danhSachKhuyenMai;
    }

    private void pruductLayout() {
        txtSoLuong.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Số lượng...");
    }

    private void tableThuocLayout() {
        String[] header = new String[]{"STT", "Mã thuốc", "Tên thuốc",
            "Đơn vị tính", "Số lượng", "Đơn giá"};
        modal = new DefaultTableModel();
        modal.setColumnIdentifiers(header);
        table.setModel(modal);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(centerRenderer);
        }
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        rightRenderer.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        table.getColumnModel().getColumn(5).setCellRenderer(rightRenderer);
        table.setDefaultRenderer(Object.class, centerRenderer);
        table.getColumnModel().getColumn(0).setPreferredWidth(30);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);
        table.getColumnModel().getColumn(4).setPreferredWidth(60);
        table.getColumnModel().getColumn(5).setPreferredWidth(60);
        loadTable(listThuoc);
        sortTable();
    }

    public void loadTable(List<Thuoc> list) {
        modal.setRowCount(0);
        listThuoc = list;
        int stt = 1;
        for (Thuoc e : listThuoc) {
            modal.addRow(new Object[]{String.valueOf(stt), e.getId(),
                e.getTenThuoc(), e.getDonViTinh().getTen(),
                e.getSoLuongTon(), Formatter.FormatVND(e.getDonGia())});
            stt++;
        }
    }

    private void sortTable() {
        table.setAutoCreateRowSorter(true);
        TableSorter.configureTableColumnSorter(table, 0,
                TableSorter.STRING_COMPARATOR);
    }

    private void tableCartLayout() {
        modalCart = new DefaultTableModel();
        String[] header = new String[]{"STT", "Tên thuốc", "Số lượng", "Đơn giá", "Thành tiền"};
        modalCart.setColumnIdentifiers(header);
        tableCart.setModel(modalCart);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tableCart.getColumnCount(); i++) {
            tableCart.getColumnModel().getColumn(i).setHeaderRenderer(centerRenderer);
        }
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        rightRenderer.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        tableCart.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);
        DefaultTableCellRenderer rightRendererThanhTien = new DefaultTableCellRenderer();
        rightRendererThanhTien.setHorizontalAlignment(JLabel.RIGHT);
        rightRendererThanhTien.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        tableCart.getColumnModel().getColumn(4).setCellRenderer(rightRendererThanhTien);
        tableCart.setDefaultRenderer(Object.class, centerRenderer);
        tableCart.getColumnModel().getColumn(0).setPreferredWidth(30);
        tableCart.getColumnModel().getColumn(1).setPreferredWidth(200);
        tableCart.getColumnModel().getColumn(1).setPreferredWidth(170);
        tableCart.getColumnModel().getColumn(2).setPreferredWidth(50);
        tableCart.getColumnModel().getColumn(3).setPreferredWidth(75);
        tableCart.getColumnModel().getColumn(4).setPreferredWidth(75);
        loadTableCTHD(listCTHD);
        sortTable();
    }

    public void loadTableCTHD(List<ChiTietHoaDon> list) {
        modalCart.setRowCount(0);
        listCTHD = list;
        int stt = 1;
        double sum = 0;
        for (ChiTietHoaDon e : listCTHD) {
            sum += e.getThanhTien();
            modalCart.addRow(new Object[]{String.valueOf(stt),
                e.getThuoc().getTenThuoc(),
                e.getSoLuong(),
                Formatter.FormatVND(e.getDonGia()), Formatter.FormatVND(e.getThanhTien())});
            stt++;
        }
        txtTong.setText(Formatter.FormatVND(sum));
    }

    private void billLayout() {
        btnAddCustomer.putClientProperty(FlatClientProperties.STYLE, "arc: 15");
        formatNumberFields();
        txtMaHoaDon.setText(BillGenerator.generateBillIdHD());
    }

    private void formatNumberFields() {
        String txtTongFormat = Formatter.FormatVND(Double.parseDouble(txtTong.getText()));
        txtTong.setText(txtTongFormat);
    }

    private boolean isValidHoaDon() {
        if (Validation.isEmpty(txtTienKhachDua.getText().trim())) {
            txtTienKhachDua.requestFocus();
            return false;
        }
        if (listCTHD.isEmpty()) {
            MessageDialog.warring(this, "Vui lòng chọn sản phẩm!");
            return false;
        }
        if (Validation.isEmpty(txtSdtKH.getText())) {
            MessageDialog.warring(this, "Vui lòng chọn khách hàng!");
            txtSdtKH.requestFocus();
            return false;
        }
        try {
            double tienKhachDua = Double.parseDouble(txtTienKhachDua.getText());
            if (tienKhachDua < 0) {
                MessageDialog.warring(this, "Tiền khách đưa phải >= 0");
                Validation.resetTextfield(txtTienKhachDua);
                return false;
            }
        } catch (NumberFormatException e) {
            MessageDialog.warring(this, "Tiền khách đưa phải là số!");
            Validation.resetTextfield(txtTienKhachDua);
            return false;
        }
        return true;
    }

    private boolean isValidChiTietHoaDon() {
        if (Validation.isEmpty(txtSoLuong.getText().trim())) {
            MessageDialog.warring(this, "Số lượng không được để trống!");
            txtSoLuong.requestFocus();
            return false;
        } else {
            try {
                Thuoc selectedThuoc = THUOC_CON.selectById(txtMaThuoc.getText());

                if (selectedThuoc == null) {
                    MessageDialog.warring(this, "Vui lòng chọn sản phẩm");
                    return false;
                }

                int soLuongTon = selectedThuoc.getSoLuongTon();
                int sl = Integer.parseInt(txtSoLuong.getText());
                if (sl < 0) {
                    MessageDialog.warring(this, "Số lượng đưa phải >= 0");
                    txtSoLuong.requestFocus();
                    return false;
                } else if (soLuongTon < sl) {
                    MessageDialog.warring(this, "Không đủ số lượng!");
                    txtSoLuong.requestFocus();
                    return false;
                }
            } catch (NumberFormatException e) {
                MessageDialog.warring(this, "Số lượng đưa phải là số!");
                txtSoLuong.requestFocus();
                return false;
            }
        }
        Thuoc selectedThuoc = THUOC_CON.selectById(txtMaThuoc.getText());
        for (ChiTietHoaDon cthd : listCTHD) {
            if (cthd.getThuoc().equals(selectedThuoc)) {
                MessageDialog.warring(this, "LƯU Ý:\n" + cthd.getThuoc().getTenThuoc()
                        + " đã tồn tại trong giỏ hàng!\n"
                        + "Nếu bạn muốn cập nhật số lượng, vui lòng gỡ bỏ thuốc này trước.");
                return false;
            }
        }
        return true;
    }

    private HoaDon getInputHoaDon() {
        String idHD = txtMaHoaDon.getText();
        Timestamp thoiGian = new Timestamp(System.currentTimeMillis());
        NhanVien nhanVien = tk.getNhanVien();
        KhachHang khachHang = new KhachHangController().selectBySdt(txtSdtKH.getText());
        double tongTien = Formatter.unformatVND(txtTong.getText());
        return new HoaDon(idHD, thoiGian, nhanVien, khachHang, tongTien);
    }

    private ChiTietHoaDon getInputChiTietHoaDon() {
        HoaDon hoaDon = getInputHoaDon();
        Thuoc thuoc = THUOC_CON.selectById(txtMaThuoc.getText());
        int soLuong = Integer.parseInt(txtSoLuong.getText());
        double donGia = thuoc.getDonGia();
        return new ChiTietHoaDon(hoaDon, thuoc, soLuong, donGia);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        actionPanel = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txtMaThuoc = new javax.swing.JTextField();
        jPanel13 = new javax.swing.JPanel();
        txtSoLuong = new javax.swing.JTextField();
        btnAddCart = new javax.swing.JButton();
        tablePanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        billPanel = new javax.swing.JPanel();
        cardPanel = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableCart = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        btnThongTinThuoc = new javax.swing.JButton();
        btnDeleteCartItem = new javax.swing.JButton();
        billInfoPanel = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtMaHoaDon = new javax.swing.JTextField();
        jPanel25 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txtSdtKH = new javax.swing.JTextField();
        btnAddCustomer = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtHoTenKH = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel26 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtTong = new javax.swing.JTextField();
        btnAddKhuyenMai = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtTienKhachDua = new javax.swing.JTextField();
        jPanel9 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtTienThua = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        btnHuy = new javax.swing.JButton();
        btnThanhToan = new javax.swing.JButton();

        setBackground(new java.awt.Color(230, 245, 245));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(230, 245, 245), 6, true));
        setLayout(new java.awt.BorderLayout(5, 0));

        mainPanel.setBackground(new java.awt.Color(230, 245, 245));
        mainPanel.setLayout(new java.awt.BorderLayout(5, 5));

        jPanel4.setBackground(new java.awt.Color(230, 245, 245));
        jPanel4.setPreferredSize(new java.awt.Dimension(832, 400));
        jPanel4.setLayout(new java.awt.BorderLayout(0, 5));

        actionPanel.setBackground(new java.awt.Color(255, 255, 255));
        actionPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(237, 237, 237), 2, true));
        actionPanel.setPreferredSize(new java.awt.Dimension(605, 60));
        actionPanel.setLayout(new java.awt.BorderLayout());

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 8));

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));
        jPanel12.add(jPanel14);

        jLabel10.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel10.setText("Mã thuốc:");
        jLabel10.setMaximumSize(new java.awt.Dimension(44, 40));
        jLabel10.setPreferredSize(new java.awt.Dimension(90, 40));
        jPanel12.add(jLabel10);

        txtMaThuoc.setEditable(false);
        txtMaThuoc.setText("ASZX21Z1X");
        txtMaThuoc.setFocusable(false);
        txtMaThuoc.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel12.add(txtMaThuoc);

        actionPanel.add(jPanel12, java.awt.BorderLayout.CENTER);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setPreferredSize(new java.awt.Dimension(260, 60));
        jPanel13.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 5, 8));

        txtSoLuong.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        txtSoLuong.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel13.add(txtSoLuong);

        btnAddCart.setBackground(new java.awt.Color(0, 179, 246));
        btnAddCart.setFont(new java.awt.Font("Roboto Black", 0, 16)); // NOI18N
        btnAddCart.setForeground(new java.awt.Color(255, 255, 255));
        btnAddCart.setIcon(new FlatSVGIcon("./icon/add16.svg"));
        btnAddCart.setText("THÊM");
        btnAddCart.setBorderPainted(false);
        btnAddCart.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAddCart.setFocusPainted(false);
        btnAddCart.setFocusable(false);
        btnAddCart.setPreferredSize(new java.awt.Dimension(120, 40));
        btnAddCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCartActionPerformed(evt);
            }
        });
        jPanel13.add(btnAddCart);

        actionPanel.add(jPanel13, java.awt.BorderLayout.EAST);

        jPanel4.add(actionPanel, java.awt.BorderLayout.PAGE_START);

        tablePanel.setBackground(new java.awt.Color(255, 255, 255));
        tablePanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(237, 237, 237), 2, true));
        tablePanel.setLayout(new java.awt.BorderLayout());

        jScrollPane1.setBorder(null);

        table.setModel(new javax.swing.table.DefaultTableModel(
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
        table.setFocusable(false);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        tablePanel.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel4.add(tablePanel, java.awt.BorderLayout.CENTER);

        mainPanel.add(jPanel4, java.awt.BorderLayout.CENTER);

        add(mainPanel, java.awt.BorderLayout.CENTER);

        billPanel.setBackground(new java.awt.Color(230, 245, 245));
        billPanel.setPreferredSize(new java.awt.Dimension(460, 800));
        billPanel.setLayout(new java.awt.BorderLayout(0, 5));

        cardPanel.setBackground(new java.awt.Color(255, 255, 255));
        cardPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 238, 238), 2, true));
        cardPanel.setPreferredSize(new java.awt.Dimension(650, 500));
        cardPanel.setLayout(new java.awt.BorderLayout());

        jScrollPane2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(230, 230, 230), 1, true));
        jScrollPane2.setPreferredSize(new java.awt.Dimension(400, 402));

        tableCart.setModel(new javax.swing.table.DefaultTableModel(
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
        tableCart.setFocusable(false);
        tableCart.setPreferredSize(new java.awt.Dimension(250, 80));
        jScrollPane2.setViewportView(tableCart);

        cardPanel.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel3.setBackground(new java.awt.Color(102, 204, 255));
        jPanel3.setMinimumSize(new java.awt.Dimension(100, 60));
        jPanel3.setPreferredSize(new java.awt.Dimension(500, 30));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Roboto Medium", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Giỏ hàng");
        jPanel3.add(jLabel1, java.awt.BorderLayout.CENTER);

        cardPanel.add(jPanel3, java.awt.BorderLayout.NORTH);

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setForeground(new java.awt.Color(255, 255, 255));
        jPanel20.setPreferredSize(new java.awt.Dimension(456, 42));
        jPanel20.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 6, 2));

        btnThongTinThuoc.setIcon(new FlatSVGIcon("./icon/info.svg"));
        btnThongTinThuoc.setBorderPainted(false);
        btnThongTinThuoc.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnThongTinThuoc.setFocusPainted(false);
        btnThongTinThuoc.setFocusable(false);
        btnThongTinThuoc.setPreferredSize(new java.awt.Dimension(50, 50));
        btnThongTinThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThongTinThuocActionPerformed(evt);
            }
        });
        jPanel20.add(btnThongTinThuoc);

        btnDeleteCartItem.setBackground(new java.awt.Color(255, 102, 102));
        btnDeleteCartItem.setFont(new java.awt.Font("Roboto Mono", 1, 14)); // NOI18N
        btnDeleteCartItem.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteCartItem.setIcon(new FlatSVGIcon("./icon/delete18.svg"));
        btnDeleteCartItem.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDeleteCartItem.setPreferredSize(new java.awt.Dimension(50, 38));
        btnDeleteCartItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteCartItemActionPerformed(evt);
            }
        });
        jPanel20.add(btnDeleteCartItem);

        cardPanel.add(jPanel20, java.awt.BorderLayout.PAGE_END);

        billPanel.add(cardPanel, java.awt.BorderLayout.CENTER);

        billInfoPanel.setBackground(new java.awt.Color(255, 255, 255));
        billInfoPanel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 238, 238), 2, true));
        billInfoPanel.setPreferredSize(new java.awt.Dimension(600, 400));
        billInfoPanel.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(102, 204, 255));
        jPanel5.setMinimumSize(new java.awt.Dimension(100, 60));
        jPanel5.setPreferredSize(new java.awt.Dimension(500, 30));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jLabel2.setFont(new java.awt.Font("Roboto Medium", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Hóa đơn");
        jPanel5.add(jLabel2, java.awt.BorderLayout.CENTER);

        billInfoPanel.add(jPanel5, java.awt.BorderLayout.NORTH);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 5, 8));

        jPanel23.setBackground(new java.awt.Color(255, 255, 255));
        jPanel23.setPreferredSize(new java.awt.Dimension(440, 140));
        jPanel23.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel4.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel4.setText("Mã hóa đơn ");
        jLabel4.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel7.add(jLabel4);

        txtMaHoaDon.setEditable(false);
        txtMaHoaDon.setFont(new java.awt.Font("Roboto Mono", 1, 14)); // NOI18N
        txtMaHoaDon.setText("Z2NX8CN1A");
        txtMaHoaDon.setFocusable(false);
        txtMaHoaDon.setPreferredSize(new java.awt.Dimension(200, 40));
        jPanel7.add(txtMaHoaDon);

        jPanel23.add(jPanel7);

        jPanel25.setBackground(new java.awt.Color(255, 255, 255));
        jPanel25.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel8.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel8.setText("Số điện thoại:");
        jLabel8.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel25.add(jLabel8);

        txtSdtKH.setPreferredSize(new java.awt.Dimension(200, 40));
        txtSdtKH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSdtKHActionPerformed(evt);
            }
        });
        txtSdtKH.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSdtKHKeyReleased(evt);
            }
        });
        jPanel25.add(txtSdtKH);

        btnAddCustomer.setIcon(new FlatSVGIcon("./icon/add.svg"));
        btnAddCustomer.setBorderPainted(false);
        btnAddCustomer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAddCustomer.setFocusPainted(false);
        btnAddCustomer.setFocusable(false);
        btnAddCustomer.setPreferredSize(new java.awt.Dimension(40, 40));
        btnAddCustomer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCustomerActionPerformed(evt);
            }
        });
        jPanel25.add(btnAddCustomer);

        jPanel23.add(jPanel25);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel3.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel3.setText("Tên khách hàng");
        jLabel3.setMaximumSize(new java.awt.Dimension(44, 40));
        jLabel3.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel2.add(jLabel3);

        txtHoTenKH.setPreferredSize(new java.awt.Dimension(200, 40));
        jPanel2.add(txtHoTenKH);

        jPanel23.add(jPanel2);

        jPanel6.add(jPanel23);

        jSeparator1.setPreferredSize(new java.awt.Dimension(400, 3));
        jPanel6.add(jSeparator1);

        jPanel26.setBackground(new java.awt.Color(255, 255, 255));
        jPanel26.setPreferredSize(new java.awt.Dimension(440, 150));
        jPanel26.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel7.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 51, 0));
        jLabel7.setText("Tổng hóa đơn:");
        jLabel7.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel11.add(jLabel7);

        txtTong.setEditable(false);
        txtTong.setFont(new java.awt.Font("Roboto Mono Medium", 0, 14)); // NOI18N
        txtTong.setForeground(new java.awt.Color(255, 51, 0));
        txtTong.setText("1000000");
        txtTong.setFocusable(false);
        txtTong.setPreferredSize(new java.awt.Dimension(200, 40));
        txtTong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTongActionPerformed(evt);
            }
        });
        jPanel11.add(txtTong);

        jPanel26.add(jPanel11);

        btnAddKhuyenMai.setIcon(new FlatSVGIcon("./icon/add.svg"));
        btnAddKhuyenMai.setBorderPainted(false);
        btnAddKhuyenMai.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAddKhuyenMai.setFocusPainted(false);
        btnAddKhuyenMai.setFocusable(false);
        btnAddKhuyenMai.setPreferredSize(new java.awt.Dimension(40, 40));
        btnAddKhuyenMai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddKhuyenMaiActionPerformed(evt);
            }
        });
        jPanel26.add(btnAddKhuyenMai);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel6.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel6.setText("Tiền khách đưa:");
        jLabel6.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel10.add(jLabel6);

        txtTienKhachDua.setPreferredSize(new java.awt.Dimension(200, 40));
        txtTienKhachDua.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTienKhachDuaKeyReleased(evt);
            }
        });
        jPanel10.add(txtTienKhachDua);

        jPanel26.add(jPanel10);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 0));

        jLabel5.setFont(new java.awt.Font("Roboto", 0, 14)); // NOI18N
        jLabel5.setText("Tiền thừa:");
        jLabel5.setPreferredSize(new java.awt.Dimension(120, 40));
        jPanel9.add(jLabel5);

        txtTienThua.setEditable(false);
        txtTienThua.setFont(new java.awt.Font("Roboto Mono Medium", 0, 14)); // NOI18N
        txtTienThua.setFocusable(false);
        txtTienThua.setPreferredSize(new java.awt.Dimension(200, 40));
        jPanel9.add(txtTienThua);

        jPanel26.add(jPanel9);

        jPanel6.add(jPanel26);

        billInfoPanel.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        btnHuy.setBackground(new java.awt.Color(255, 102, 102));
        btnHuy.setFont(new java.awt.Font("Roboto Mono Medium", 0, 16)); // NOI18N
        btnHuy.setForeground(new java.awt.Color(255, 255, 255));
        btnHuy.setText("HỦY BỎ");
        btnHuy.setBorderPainted(false);
        btnHuy.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnHuy.setFocusPainted(false);
        btnHuy.setFocusable(false);
        btnHuy.setPreferredSize(new java.awt.Dimension(200, 40));
        btnHuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyActionPerformed(evt);
            }
        });
        jPanel8.add(btnHuy);

        btnThanhToan.setBackground(new java.awt.Color(0, 204, 51));
        btnThanhToan.setFont(new java.awt.Font("Roboto Mono Medium", 0, 16)); // NOI18N
        btnThanhToan.setForeground(new java.awt.Color(255, 255, 255));
        btnThanhToan.setText("THANH TOÁN");
        btnThanhToan.setBorderPainted(false);
        btnThanhToan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnThanhToan.setFocusPainted(false);
        btnThanhToan.setFocusable(false);
        btnThanhToan.setPreferredSize(new java.awt.Dimension(200, 40));
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });
        jPanel8.add(btnThanhToan);

        billInfoPanel.add(jPanel8, java.awt.BorderLayout.PAGE_END);

        billPanel.add(billInfoPanel, java.awt.BorderLayout.SOUTH);

        add(billPanel, java.awt.BorderLayout.EAST);
    }// </editor-fold>//GEN-END:initComponents

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        int row = table.getSelectedRow();
        String idThuoc = modal.getValueAt(row, 1).toString();
        Thuoc e = THUOC_CON.selectById(idThuoc);
        txtMaThuoc.setText(e.getId());
    }//GEN-LAST:event_tableMouseClicked

    private void btnAddCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCartActionPerformed
        if (isValidChiTietHoaDon()) {
            ChiTietHoaDon cthd = getInputChiTietHoaDon();
            listCTHD.add(cthd);
            loadTableCTHD(listCTHD);
            Thuoc thuoc = THUOC_CON.selectById(txtMaThuoc.getText());
            int updatedSoLuongTon = thuoc.getSoLuongTon() - cthd.getSoLuong();
            THUOC_CON.updateSoLuongTon(thuoc, updatedSoLuongTon);
            loadTable(THUOC_CON.getAllList());
            txtSoLuong.setText("");
        }
    }//GEN-LAST:event_btnAddCartActionPerformed

    private void btnDeleteCartItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteCartItemActionPerformed
        if (MessageDialog.confirm(this, "Bạn có chắc muốc xóa khỏi giỏ hàng?",
                "Xóa thuốc khỏi giỏ hàng")) {
            if (listCTHD.isEmpty()) {
                MessageDialog.error(this, "Không có sản phẩm trong giỏ hàng!");
                return;
            }
            ChiTietHoaDon cthd = listCTHD.get(tableCart.getSelectedRow());
            listCTHD.remove(tableCart.getSelectedRow());
            loadTableCTHD(listCTHD);
            Thuoc thuocCTHD = cthd.getThuoc();
            Thuoc thuoc = listThuoc.get(listThuoc.indexOf(thuocCTHD));
            int updatedSoLuongTon = thuoc.getSoLuongTon() + cthd.getSoLuong();
            THUOC_CON.updateSoLuongTon(thuoc, updatedSoLuongTon);
            loadTable(THUOC_CON.getAllList());
        }
    }//GEN-LAST:event_btnDeleteCartItemActionPerformed

    private void btnAddCustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCustomerActionPerformed
        CreateKhachHangDialog dialog = new CreateKhachHangDialog(null, true, new KhachHangPage());
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);

        if (dialog.getKhachHang() != null) {
            selectedCustomer = (KhachHang) dialog.getKhachHang(); // Lưu thông tin khách hàng
        }
    }//GEN-LAST:event_btnAddCustomerActionPerformed

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        if (MessageDialog.confirm(this, "Xác nhận hủy hóa đơn?", "Hủy hóa đơn")) {
            for (ChiTietHoaDon cthd : listCTHD) {
                Thuoc thuocCTHD = cthd.getThuoc();
                Thuoc thuoc = listThuoc.get(listThuoc.indexOf(thuocCTHD));
                int updatedSoLuongTon = thuoc.getSoLuongTon() + cthd.getSoLuong();
                THUOC_CON.updateSoLuongTon(thuoc, updatedSoLuongTon);
            }
            main.setPanel(new HoaDonPage(main));
        }
    }//GEN-LAST:event_btnHuyActionPerformed

    private boolean isValidPayment() {
        if (isValidHoaDon()) {
            double tongTien = Formatter.unformatVND(txtTong.getText());
            double tienKhachDua = Double.parseDouble(txtTienKhachDua.getText());
            if (tienKhachDua < tongTien) {
                MessageDialog.warring(this, "Không đủ tiền thanh toán!");
                txtTienKhachDua.requestFocus();
                return false;
            }
        }
        return true;
    }

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        if (isValidHoaDon() && isValidPayment()) {
            if (MessageDialog.confirm(this, "Xác nhận thanh toán?", "Lập hóa đơn")) {
                HoaDon hd = getInputHoaDon();
                HD_CON.create(hd);
                CTHD_CON.create(listCTHD);
                MessageDialog.info(this, "Lập hóa đơn thành công!");
                if (MessageDialog.confirm(this, "Bạn có muốn in hóa đơn không?", "In hóa đơn")) {
                    new WritePDF().printHoaDon(hd, listCTHD);
                }
                main.setPanel(new HoaDonPage(main));
            }
        }
    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void txtSdtKHKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSdtKHKeyReleased
        String sdt = txtSdtKH.getText().trim();
        if (sdt.length() > 10) {
            MessageDialog.error(this, "Đã qua giới hạn 10 chữ số, không tìm thấy khách hàng");
            txtHoTenKH.setText("");
            txtHoTenKH.setEnabled(true);
            return;
        }
        if (sdt.length() == 10) {
            KhachHang kh = new KhachHangController().selectBySdt(sdt);
            if (kh == null) {
                MessageDialog.error(this, "Không tìm thấy khách hàng!");
                txtHoTenKH.setText("");
                txtHoTenKH.setEnabled(true);
            } else {
                selectedCustomer = kh;
                String hangMuc = kh.getHangMuc();
                txtHoTenKH.setText(kh.getHoTen());
                txtHoTenKH.setEnabled(false);
            }
        } else {
            txtHoTenKH.setText("");
            txtHoTenKH.setEnabled(true);
        }
    }//GEN-LAST:event_txtSdtKHKeyReleased

    private void txtTienKhachDuaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTienKhachDuaKeyReleased
        if (isValidHoaDon()) {
            Double tong = Formatter.unformatVND(txtTong.getText());
            Double tienKhachDua = Double.valueOf(txtTienKhachDua.getText());
            Double tienThua = tienKhachDua - tong;
            if (tienThua <= 0) {
                tienThua = 0.0;
            }
            txtTienThua.setText(Formatter.FormatVND(tienThua));
        }
    }//GEN-LAST:event_txtTienKhachDuaKeyReleased

    private void btnThongTinThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThongTinThuocActionPerformed
        try {
            int row = table.getSelectedRow();
            String id = table.getValueAt(row, 1).toString();
            Thuoc thuoc = THUOC_CON.selectById(id);

            DetailThuocDialog dialog = new DetailThuocDialog(null, true, thuoc);
            dialog.setVisible(true);
        } catch (Exception e) {
            MessageDialog.error(this, "Vui lòng chọn dòng cần thực hiện!");
        }
    }//GEN-LAST:event_btnThongTinThuocActionPerformed

    private void btnAddKhuyenMaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddKhuyenMaiActionPerformed
        // Kiểm tra xem khách hàng đã được chọn chưa
        if (selectedCustomer == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng tìm kiếm khách hàng trước.");
            return;
        }

        // Lấy hạng mức của khách hàng
        String hangMucKH = selectedCustomer.getHangMuc();

        List<KhuyenMai> danhSachKhuyenMai = getDanhSachKhuyenMai(); // Giả sử bạn có phương thức này

        // Kiểm tra nếu danh sách khuyến mãi là null
        if (danhSachKhuyenMai == null) {
            JOptionPane.showMessageDialog(this, "Không thể lấy danh sách khuyến mãi.");
            return;
        }

        // Lọc các khuyến mãi có hạng mức áp dụng trùng với hạng mức của khách hàng và đang chạy
        List<KhuyenMai> khuyenMaiApDung = new ArrayList<>();
        for (KhuyenMai km : danhSachKhuyenMai) {
            TinhTrangKM tinhTrang = TinhTrangKM.fromString(km.getTinhTrang()); // Sử dụng fromString() để chuyển đổi
            if (km.getHangMucApDung().equalsIgnoreCase(hangMucKH) && tinhTrang == TinhTrangKM.DANGCHAY) {
                // Xử lý logic khi khuyến mãi đang chạy
                khuyenMaiApDung.add(km);// Thêm vào danh sách khuyến mãi áp dụng
            }
        }

        // Nếu không có khuyến mãi nào phù hợp, thông báo cho người dùng
        if (khuyenMaiApDung.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có khuyến mãi nào áp dụng cho khách hàng này hoặc khuyến mãi không hợp lệ.");
            return;
        }

        // Hiển thị hộp thoại chọn khuyến mãi
        KhuyenMaiSelectionDialog dialog = new KhuyenMaiSelectionDialog(null, true, khuyenMaiApDung); // Truyền danh sách khuyến mãi
        dialog.setVisible(true); // Hiển thị hộp thoại

        if (dialog != null) {
            // Sau khi chọn khuyến mãi, lấy khuyến mãi đã chọn
            KhuyenMai selectedKhuyenMai = dialog.getSelectedKhuyenMai();

            if (selectedKhuyenMai != null) {
                // Lấy tổng tiền gốc từ txtTong
                String tongTienText = txtTong.getText().replace(",", "").replace("VND", "").trim();

                try {
                    // Làm sạch chuỗi tổng tiền
                    tongTienText = tongTienText.replaceAll("[^\\d.]", "");
                    if (tongTienText.isEmpty()) {
                        throw new NumberFormatException("Giá trị tổng tiền không hợp lệ.");
                    }

                    BigDecimal tongTienGoc = new BigDecimal(tongTienText); // Sử dụng BigDecimal để tính chính xác
                    BigDecimal giamGia = selectedKhuyenMai.getGiamGia(); // Giá trị giảm giá
                    BigDecimal tongTienSauGiam = tongTienGoc.subtract(giamGia); // Tính tổng tiền sau giảm giá

                    // Kiểm tra nếu tổng tiền sau giảm giá < 0
                    if (tongTienSauGiam.compareTo(BigDecimal.ZERO) < 0) {
                        BigDecimal tienThua = tongTienSauGiam.abs(); // Tiền thừa là giá trị tuyệt đối của tổng tiền âm
                        txtTienThua.setText(Formatter.FormatVND(tienThua.doubleValue())); // Cập nhật tiền thừa
                        tongTienSauGiam = BigDecimal.ZERO; // Tổng tiền sau giảm giá là 0
                    } else {
                        txtTienThua.setText("0 VND"); // Không có tiền thừa
                    }

                    // Hiển thị tổng tiền sau giảm giá
                    txtTong.setText(Formatter.FormatVND(tongTienSauGiam.doubleValue()));

                    // Thông báo áp dụng khuyến mãi
                    JOptionPane.showMessageDialog(this, "Đã áp dụng khuyến mãi: " + selectedKhuyenMai.getTenKhuyenMai()
                            + "\nTiền giảm: " + Formatter.FormatVND(giamGia.doubleValue()));
                } catch (NumberFormatException e) {
                    // Nếu tổng tiền không hợp lệ, thông báo lỗi
                    JOptionPane.showMessageDialog(this, "Giá trị tổng tiền không hợp lệ. Vui lòng kiểm tra lại.");
                }
            }
        }
    }//GEN-LAST:event_btnAddKhuyenMaiActionPerformed

    private void txtTongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTongActionPerformed

    private void txtSdtKHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSdtKHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSdtKHActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel actionPanel;
    private javax.swing.JPanel billInfoPanel;
    private javax.swing.JPanel billPanel;
    private javax.swing.JButton btnAddCart;
    private javax.swing.JButton btnAddCustomer;
    private javax.swing.JButton btnAddKhuyenMai;
    private javax.swing.JButton btnDeleteCartItem;
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JButton btnThongTinThuoc;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTable table;
    private javax.swing.JTable tableCart;
    private javax.swing.JPanel tablePanel;
    private javax.swing.JTextField txtHoTenKH;
    private javax.swing.JTextField txtMaHoaDon;
    private javax.swing.JTextField txtMaThuoc;
    private javax.swing.JTextField txtSdtKH;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtTienKhachDua;
    private javax.swing.JTextField txtTienThua;
    private javax.swing.JTextField txtTong;
    // End of variables declaration//GEN-END:variables

}
