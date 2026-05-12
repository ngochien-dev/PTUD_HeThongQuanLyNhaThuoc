package controller;

import dao.DoiTraDAO;
import entities.DoiTra;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ngochien
 */
public class DoiTraController extends InterfaceController<DoiTra, String> {

    public DoiTraDAO DT_DAO = new DoiTraDAO();

    public DoiTraController() {
    }

    @Override
    public void create(DoiTra e) {
        DT_DAO.create(e);
    }

    @Override
    public void update(DoiTra e) {
        DT_DAO.update(e);
    }

    @Override
    public void deleteById(String id) {
        DT_DAO.deleteById(id);
    }

    @Override
    public List<DoiTra> getAllList() {
        return DT_DAO.selectAll();
    }

    @Override
    public DoiTra selectById(String id) {
        return DT_DAO.selectById(id);
    }

    public List<DoiTra> getSearchTable(String text, String searchType) {
        text = text.toLowerCase();
        List result = new ArrayList<DoiTra>();
        switch (searchType) {
            case "Tất cả" -> {
                for (DoiTra e : this.getAllList()) {
                    if (e.getId().toLowerCase().contains(text)
                            || e.getKhachHang().getHoTen().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            case "Mã" -> {
                for (DoiTra e : this.getAllList()) {
                    if (e.getId().toLowerCase().contains(text)) {
                        result.add(e);
                    }
                }
            }
            case "Tên khách hàng" -> {
                for (DoiTra e : this.getAllList()) {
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

    public List<DoiTra> getFilterTable(String tenNV, double fromPrice, double toPrice) {
        List<DoiTra> result = new ArrayList<>();
        for (DoiTra e : this.getAllList()) {
            boolean matchTenNV = (tenNV == null || tenNV.isEmpty() || tenNV.equals("Tất cả") || e.getNhanVien().getHoTen().equals(tenNV));
            boolean matchKhoangGia = (fromPrice <= 0 && toPrice <= 0)
                    || (e.getTongTien() >= Math.max(0, fromPrice) && e.getTongTien() <= (toPrice > 0 ? toPrice : Double.MAX_VALUE));
            if (matchTenNV && matchKhoangGia) {
                result.add(e);
            }
        }
        return result;
    }

}
