package controller;

import dao.HoaDonDAO;
import entities.HoaDon;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author ngochien
 */
public class HoaDonController extends InterfaceController<HoaDon, String> {

    public HoaDonDAO HD_DAO = new HoaDonDAO();

    public HoaDonController() {
    }

    @Override
    public void create(HoaDon e) {
        HD_DAO.create(e);
    }

    @Override
    public void update(HoaDon e) {
        HD_DAO.update(e);
    }

    @Override
    public void deleteById(String id) {
        HD_DAO.deleteById(id);
    }

    @Override
    public List<HoaDon> getAllList() {
        return HD_DAO.selectAll();
    }

    @Override
    public HoaDon selectById(String id) {
        return HD_DAO.selectById(id);
    }

    public List<HoaDon> getSearchTable(String text, String searchType) {
        text = text.toLowerCase();
        List result = new ArrayList<HoaDon>();
        switch (searchType) {
            case "Tất cả" -> {
                for (HoaDon e : this.getAllList()) {
                    if (e.getId().toLowerCase().contains(text)
                            || e.getKhachHang().getHoTen().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            case "Mã" -> {
                for (HoaDon e : this.getAllList()) {
                    if (e.getId().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            case "Tên khách hàng" -> {
                for (HoaDon e : this.getAllList()) {
                    if (e.getKhachHang().getHoTen().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            default ->
                throw new AssertionError();
        }
        return result;
    }

    public List<HoaDon> getFilterTable(String tenNV, double fromPrice, double toPrice) {
        List<HoaDon> result = new ArrayList<>();
        for (HoaDon e : this.getAllList()) {
            boolean matchTenNV = (tenNV == null || tenNV.isEmpty() || tenNV.equals("Tất cả") || e.getNhanVien().getHoTen().equals(tenNV));
            boolean matchKhoangGia = (fromPrice <= 0 && toPrice <= 0)
                    || (e.getTongTien() >= Math.max(0, fromPrice) && e.getTongTien() <= (toPrice > 0 ? toPrice : Double.MAX_VALUE));
            if (matchTenNV && matchKhoangGia) {
                result.add(e);
            }
        }
        return result;
    }

    public HoaDon getHoaDonById(String hoaDonId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void updateHoaDon(HoaDon hoaDon) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
