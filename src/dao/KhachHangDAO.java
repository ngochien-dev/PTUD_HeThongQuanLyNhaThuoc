package dao;

import connectDB.JDBCConnection;
import entities.KhachHang;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO extends InterfaceDAO<KhachHang, String> {

    private final String INSERT_SQL = "INSERT INTO KhachHang values (?,?,?,?,?,?,?)";
    private final String UPDATE_SQL = "UPDATE KhachHang SET hoTen=?, sdt=?, gioiTinh=?, ngayThamGia=?, hangMuc=? WHERE idKH=?";
    private final String DELETE_BY_ID = "DELETE from KhachHang where idKH = ?";

    private final String SELECT_ALL_SQL = "SELECT * FROM KhachHang ORDER BY ngayThamGia";
    private final String SELECT_BY_ID = "SELECT * FROM KhachHang WHERE idKH = ?";
    private final String SELECT_BY_SDT = "SELECT * FROM KhachHang WHERE sdt = ?";

    @Override
    public void create(KhachHang e) {
        if (e.getHangMuc() == null || e.getHangMuc().isEmpty()) {
            e.setHangMuc("Bạc");
        }
        JDBCConnection.update(INSERT_SQL, e.getId(), e.getHoTen(), e.getSdt(), e.getGioiTinh(), e.getNgayThamGia(), e.getHangMuc(), e.getTongChiTieu());
    }

    @Override
    public void update(KhachHang e) {
        JDBCConnection.update(UPDATE_SQL, e.getHoTen(), e.getSdt(), e.getGioiTinh(), e.getNgayThamGia(), e.getHangMuc(), e.getId());
    }

    @Override
    public void deleteById(String id) {
        JDBCConnection.update(DELETE_BY_ID, id);
    }

    @Override
    protected List<KhachHang> selectBySql(String sql, Object... args) {
        List<KhachHang> listE = new ArrayList<>();
        try {
            ResultSet rs = JDBCConnection.query(sql, args);
            while (rs.next()) {
                KhachHang e = new KhachHang();
                e.setId(rs.getString("idKH"));
                e.setHoTen(rs.getString("hoTen"));
                e.setSdt(rs.getString("sdt"));
                e.setGioiTinh(rs.getString("gioiTinh"));
                e.setNgayThamGia(rs.getDate("ngayThamGia"));
                e.setHangMuc(rs.getString("hangMuc"));
                e.setTongChiTieu(rs.getDouble("tongChiTieu"));
                listE.add(e);
            }
            rs.getStatement().getConnection().close();
            return listE;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<KhachHang> selectAll() {
        return this.selectBySql(SELECT_ALL_SQL);
    }

    @Override
    public KhachHang selectById(String id) {
        List<KhachHang> list = selectBySql(SELECT_BY_ID, id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public KhachHang selectBySdt(String sdt) {
        List<KhachHang> list = selectBySql(SELECT_BY_SDT, sdt);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public List<KhachHang> selectByName(String name) {
        String sql = "SELECT * FROM KhachHang WHERE hoTen LIKE ?";
        return selectBySql(sql, "%" + name + "%");
    }

//    public void capNhatHangMucToanBo() {
//        String sql = """
//        UPDATE KhachHang
//        SET hangMuc = CASE
//            WHEN tongChiTieu >= 3000000 THEN N'Kim Cương'
//            WHEN tongChiTieu >= 1000000 THEN N'Vàng'
//            ELSE N'Bạc'
//        END
//    """;
//        JDBCConnection.update(sql);
//    }
}
