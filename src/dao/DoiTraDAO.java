package dao;

import connectDB.JDBCConnection;
import entities.DoiTra;
import entities.KhachHang;
import entities.NhanVien;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ngochien
 */
public class DoiTraDAO extends InterfaceDAO<DoiTra, String> {

    private final String INSERT_SQL = "INSERT INTO DoiTra values (?,?,?,?,?)";
    private final String UPDATE_SQL = "UPDATE DoiTra SET thoiGian=?, idNV=?, idKH=?, tongTien=? WHERE idDT=?";
    private final String DELETE_BY_ID = "DELETE from DoiTra WHERE idDT = ?";

    private final String SELECT_ALL_SQL
            = "SELECT DoiTra.idDT, DoiTra.thoiGian, DoiTra.idNV, DoiTra.idKH, DoiTra.tongTien, "
            + "NhanVien.hoTen AS tenNV, NhanVien.sdt AS sdtNV, NhanVien.gioiTinh AS gioiTinhNV, NhanVien.namSinh, NhanVien.ngayVaoLam, "
            + "KhachHang.hoTen AS tenKH, KhachHang.sdt AS sdtKH, KhachHang.gioiTinh AS gioiTinhKH, KhachHang.ngayThamGia "
            + "FROM DoiTra "
            + "INNER JOIN NhanVien ON DoiTra.idNV = NhanVien.idNV "
            + "INNER JOIN KhachHang ON DoiTra.idKH = KhachHang.idKH "
            + "ORDER BY DoiTra.thoiGian ";

    private final String SELECT_BY_ID
            = "SELECT DoiTra.idDT, DoiTra.thoiGian, DoiTra.idNV, DoiTra.idKH, DoiTra.tongTien, "
            + "NhanVien.hoTen AS tenNV, NhanVien.sdt AS sdtNV, NhanVien.gioiTinh AS gioiTinhNV, NhanVien.namSinh, NhanVien.ngayVaoLam, "
            + "KhachHang.hoTen AS tenKH, KhachHang.sdt AS sdtKH, KhachHang.gioiTinh AS gioiTinhKH, KhachHang.ngayThamGia "
            + "FROM DoiTra "
            + "INNER JOIN NhanVien ON DoiTra.idNV = NhanVien.idNV "
            + "INNER JOIN KhachHang ON DoiTra.idKH = KhachHang.idKH "
            + "WHERE idDT = ? "
            + "ORDER BY DoiTra.thoiGian ";

    @Override
    public void create(DoiTra e) {
        JDBCConnection.update(INSERT_SQL, e.getId(), e.getThoiGian(), e.getNhanVien().getId(), e.getKhachHang().getId(), e.getTongTien());
    }

    @Override
    public void update(DoiTra e) {
        JDBCConnection.update(UPDATE_SQL, e.getThoiGian(), e.getNhanVien().getId(), e.getKhachHang().getId(), e.getTongTien(), e.getId());
    }

    @Override
    public void deleteById(String id) {
        JDBCConnection.update(DELETE_BY_ID, id);
    }

    @Override
    protected List<DoiTra> selectBySql(String sql, Object... args) {
        List<DoiTra> listE = new ArrayList<>();
        try {
            ResultSet rs = JDBCConnection.query(sql, args);
            while (rs.next()) {
                DoiTra doiTra = new DoiTra();
                doiTra.setId(rs.getString("idDT"));
                doiTra.setThoiGian(rs.getTimestamp("thoiGian"));

                NhanVien nhanVien = new NhanVien();
                nhanVien.setId(rs.getString("idNV"));
                nhanVien.setHoTen(rs.getString("tenNV"));
                nhanVien.setSdt(rs.getString("sdtNV"));
                nhanVien.setGioiTinh(rs.getString("gioiTinhNV"));
                nhanVien.setNamSinh(rs.getInt("namSinh"));
                nhanVien.setNgayVaoLam(rs.getDate("ngayVaoLam"));

                doiTra.setNhanVien(nhanVien);

                KhachHang khachHang = new KhachHang();
                khachHang.setId(rs.getString("idKH"));
                khachHang.setHoTen(rs.getString("tenKH"));
                khachHang.setSdt(rs.getString("sdtKH"));
                khachHang.setGioiTinh(rs.getString("gioiTinhKH"));
                khachHang.setNgayThamGia(rs.getDate("ngayThamGia"));

                doiTra.setKhachHang(khachHang);

                doiTra.setTongTien(rs.getDouble("tongTien"));

                listE.add(doiTra);
            }
            rs.getStatement().getConnection().close();
            return listE;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<DoiTra> selectAll() {
        return this.selectBySql(SELECT_ALL_SQL);
    }

    @Override
    public DoiTra selectById(String id) {
        List<DoiTra> list = selectBySql(SELECT_BY_ID, id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

}
