/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import connectDB.JDBCConnection;
import entities.KhuyenMai;
import entities.KhuyenMai.TinhTrangKM;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

/**
 *
 * @author lexua
 */
public class KhuyenMaiDAO extends InterfaceDAO<KhuyenMai, String> {

    private final String INSERT_SQL = "INSERT INTO KhuyenMai values (?,?,?,?,?,?,?,?)";
    private final String UPDATE_SQL = "UPDATE KhuyenMai SET tenKhuyenMai=?, loaiKhuyenMai=?, ngayBatDau=?, ngayKetThuc=?, giamGia=?, hangMucApDung=? ,tinhTrang =? where idKM=?";
    private final String DELETE_BY_ID = "DELETE from KhuyenMai where idKM = ?";

    private final String SELECT_ALL_SQL = "SELECT * FROM KhuyenMai ORDER BY tenKhuyenMai, ngayBatDau DESC";
    private final String SELECT_BY_ID = "SELECT * FROM KhuyenMai WHERE idKM = ?";
    private final String SELECT_BY_TEN = "SELECT * FROM KhuyenMai WHERE tenKhuyenMai = ?";

    @Override
    public void create(KhuyenMai e) {
        JDBCConnection.update(INSERT_SQL, e.getIdKM(), e.getTenKhuyenMai(), e.getLoaiKhuyenMai(), e.getNgayBatDau(), e.getNgayKetThuc(), e.getGiamGia(), e.getHangMucApDung(), e.getTinhTrang());
    }

    @Override
    public void update(KhuyenMai e) {
        JDBCConnection.update(UPDATE_SQL, e.getTenKhuyenMai(), e.getLoaiKhuyenMai(), e.getNgayBatDau(), e.getNgayKetThuc(), e.getGiamGia(), e.getHangMucApDung(), e.getTinhTrang(), e.getIdKM());
    }

    @Override
    public void deleteById(String k) {
        String deleteSQL = "DELETE from KhuyenMai where idKM = ?";
        JDBCConnection.update(deleteSQL, k);
    }

    @Override
    protected List<KhuyenMai> selectBySql(String sql, Object... args) {
        List<KhuyenMai> list = new ArrayList<>();
        try {
            ResultSet rs = JDBCConnection.query(sql, args);
            while (rs.next()) {
                // Sử dụng constructor có 7 tham số của KhuyenMai (không cần tinhTrang)
                KhuyenMai e = new KhuyenMai(
                        rs.getString("idKM"),
                        rs.getString("tenKhuyenMai"),
                        rs.getString("loaiKhuyenMai"),
                        new java.util.Date(rs.getDate("ngayBatDau").getTime()), // Chuyển sql.Date thành util.Date
                        new java.util.Date(rs.getDate("ngayKetThuc").getTime()), // Chuyển sql.Date thành util.Date
                        rs.getBigDecimal("giamGia"),
                        rs.getString("hangMucApDung")
                );
                list.add(e);
            }
            rs.getStatement().getConnection().close();
            return list;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public List<KhuyenMai> selectAll() {
        return this.selectBySql(SELECT_ALL_SQL);
    }

    @Override
    public KhuyenMai selectById(String id) {
        List<KhuyenMai> list = selectBySql(SELECT_BY_ID, id);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public List<KhuyenMai> selectByTen(String ten) {
        return this.selectBySql(SELECT_BY_TEN, ten);
    }

}
