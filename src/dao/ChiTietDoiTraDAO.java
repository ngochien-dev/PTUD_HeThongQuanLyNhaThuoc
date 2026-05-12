package dao;

import connectDB.JDBCConnection;
import controller.DoiTraController;
import controller.ThuocController;
import entities.ChiTietDoiTra;
import entities.DoiTra;
import entities.Thuoc;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ngochien
 */
public class ChiTietDoiTraDAO implements ChiTietInterfaceDAO<ChiTietDoiTra, String> {

    private final String INSERT_SQL = "INSERT INTO ChiTietDoiTra values (?,?,?,?)";
    private final String DELETE_BY_ID = "DELETE from ChiTietDoiTra WHERE idDT = ?";
    private final String SELECT_BY_ID = "SELECT * FROM ChiTietDoiTra WHERE idDT = ?";

    @Override
    public void create(List<ChiTietDoiTra> list) {
        for (ChiTietDoiTra e : list) {
            JDBCConnection.update(INSERT_SQL, e.getDoiTra().getId(), e.getThuoc().getId(), e.getSoLuong(), e.getDonGia());
        }
    }

    @Override
    public void update(String k, List<ChiTietDoiTra> e) {
        this.deleteById(k);
        this.create(e);
    }

    @Override
    public void deleteById(String k) {
        JDBCConnection.update(DELETE_BY_ID, k);
    }

    @Override
    public List<ChiTietDoiTra> selectAllById(String k) {
        return this.selectBySql(SELECT_BY_ID, k);
    }

    protected List<ChiTietDoiTra> selectBySql(String sql, Object... args) {
        List<ChiTietDoiTra> listE = new ArrayList<>();
        try {
            ResultSet rs = JDBCConnection.query(sql, args);
            while (rs.next()) {
                ChiTietDoiTra e = new ChiTietDoiTra();

                String idDT = rs.getString("idDT");
                DoiTra doiTra = new DoiTraController().selectById(idDT);
                e.setDoiTra(doiTra);

                String idThuoc = rs.getString("idThuoc");
                Thuoc thuoc = new ThuocController().selectById(idThuoc);
                e.setThuoc(thuoc);
                
                e.setSoLuong(rs.getInt("soLuong"));
                e.setDonGia(rs.getDouble("donGia"));
                listE.add(e);
            }
            rs.getStatement().getConnection().close();
            return listE;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
