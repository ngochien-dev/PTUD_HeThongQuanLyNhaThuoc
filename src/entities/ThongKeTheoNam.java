package entities;

/**
 *
 * @author lexua
 */
public class ThongKeTheoNam {
    private int nam;
    private double doanhThu;
    private double chiPhi;
    private int soLuong;

    public ThongKeTheoNam() {
    }

    public ThongKeTheoNam(int nam, double doanhThu, double chiPhi, int soLuong) {
        this.nam = nam;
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

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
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
        return "ThongKeChiTiet{" + "nam=" + nam + ", doanhThu=" + doanhThu + ", chiPhi=" + chiPhi + '}';
    }
    
    public double getLoiNhuan() {
        return this.doanhThu - this.chiPhi;
    }
}
