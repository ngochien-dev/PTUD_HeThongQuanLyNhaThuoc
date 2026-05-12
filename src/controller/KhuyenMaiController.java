/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import static com.itextpdf.text.pdf.PdfName.M;
import connectDB.JDBCConnection;
import java.io.File;
import dao.KhuyenMaiDAO;
import entities.KhuyenMai;
import gui.page.KhuyenMaiPage;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import utils.MessageDialog;
import utils.Validation;

/**
 *
 * @author lexua
 */
public class KhuyenMaiController extends InterfaceController<KhuyenMai, String> {

    public KhuyenMaiDAO KM_DAO = new KhuyenMaiDAO();
    public KhuyenMaiPage KM_GUI;

    public KhuyenMaiController() {
    }

    public KhuyenMaiController(KhuyenMaiPage KM_GUI) {
        this.KM_GUI = KM_GUI;
    }

    @Override
    public void create(KhuyenMai e) {
        KM_DAO.create(e);
    }

    @Override
    public void update(KhuyenMai e) {
        KM_DAO.update(e);
    }

    @Override
    public void deleteById(String id) {
        KM_DAO.deleteById(id);
    }

    @Override
    public List<KhuyenMai> getAllList() {
        return KM_DAO.selectAll();
    }

    public int getSoLuongKH() {
        return this.getAllList().size();
    }

    @Override
    public KhuyenMai selectById(String id) {
        return KM_DAO.selectById(id);
    }

    public List<KhuyenMai> getSearchTable(String text, String searchType) {
        text = text.toLowerCase();
        List result = new ArrayList<KhuyenMai>();

        switch (searchType) {
            case "Tất cả" -> {
                for (KhuyenMai e : this.getAllList()) {
                    if (e.getIdKM().toLowerCase().contains(text)
                            || e.getTenKhuyenMai().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            case "Mã" -> {
                for (KhuyenMai e : this.getAllList()) {
                    if (e.getIdKM().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            case "Tên khuyến mãi" -> {
                for (KhuyenMai e : this.getAllList()) {
                    if (e.getTenKhuyenMai().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            default ->
                throw new AssertionError();
        }

        return result;
    }

    public void createKhuyenMai(KhuyenMai nv) {
//        System.out.println("createKhuyenMai được gọi với dữ liệu: " + nv);
        try {
            KM_DAO.create(nv); // Gọi DAO để lưu dữ liệu
        } catch (Exception e) {
            System.out.println("Lỗi khi gọi DAO: " + e.getMessage());
            throw e;
        }
    }
    
//    public List<KhuyenMai> getKhuyenMaiForCustomer(String hangMuc) {
//        return KM_DAO.getKhuyenMaiByHangMuc(hangMuc);
//    }
//    
//    public void applyKhuyenMaiToInvoice(String idKH, String idKM) {
//        // Logic áp dụng khuyến mãi vào hóa đơn
//        // Ví dụ: Cập nhật vào bảng Hóa Đơn
//    }

}
