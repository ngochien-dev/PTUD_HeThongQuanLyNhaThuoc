package controller;

import dao.ChiTietDoiTraDAO;
import entities.ChiTietDoiTra;
import java.util.List;

/**
 *
 * @author ngochien
 */
public class ChiTietDoiTraController extends ChiTietInterfaceController<ChiTietDoiTra, String> {

    public ChiTietDoiTraDAO CTDT_DAO = new ChiTietDoiTraDAO();

    public ChiTietDoiTraController() {
    }

    @Override
    public void create(List<ChiTietDoiTra> e) {
        CTDT_DAO.create(e);
    }

    @Override
    public void update(String id, List<ChiTietDoiTra> e) {
        CTDT_DAO.update(id, e);
    }

    @Override
    public void deleteById(String id) {
        CTDT_DAO.deleteById(id);
    }

    @Override
    public List<ChiTietDoiTra> selectAllById(String id) {
        return CTDT_DAO.selectAllById(id);
    }
}
