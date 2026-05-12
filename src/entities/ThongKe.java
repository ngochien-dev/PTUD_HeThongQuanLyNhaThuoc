package entities;

import java.util.Date;

/**
 *
 * @author lexua
 */
public class ThongKe {

    private Date thoiGian;
    private double doanhThu;
    private double chiPhi;
    private int soLuong;

    public ThongKe() {
    }

    public ThongKe(Date thoiGian, double doanhThu, double chiPhi, int soLuong) {
        this.thoiGian = thoiGian;
        this.doanhThu = doanhThu;
        this.chiPhi = chiPhi;
        this.soLuong = soLuong;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
   
    public Date getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(Date thoiGian) {
        this.thoiGian = thoiGian;
    }

    public double getDoanhThu() {
        return doanhThu;
    }

    public void setDoanhThu(double doanhThu) {
        this.doanhThu = doanhThu;
    }

    public double getChiPhi() {
        return chiPhi;
    }

    public void setChiPhi(double chiPhi) {
        this.chiPhi = chiPhi;
    }

    @Override
    public String toString() {
        return "ThongKeDoanhThu{" + "thoiGian=" + thoiGian + ", doanhThu=" + doanhThu + ", chiPhi=" + chiPhi + '}';
    }

    public double getLoiNhuan() {
        return this.doanhThu - this.chiPhi;
    }
}
