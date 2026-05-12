package entities;

import java.util.Objects;

/**
 *
 * @author ngochien
 */
public class ChiTietDoiTra {

    private DoiTra doiTra;
    private Thuoc thuoc;
    private int soLuong;
    private double donGia;

    public ChiTietDoiTra() {
    }

    public ChiTietDoiTra(DoiTra doiTra, Thuoc thuoc, int soLuong, double donGia) {
        this.doiTra = doiTra;
        this.thuoc = thuoc;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public DoiTra getDoiTra() {
        return doiTra;
    }

    public void setDoiTra(DoiTra doiTra) {
        this.doiTra = doiTra;
    }

    public Thuoc getThuoc() {
        return thuoc;
    }

    public void setThuoc(Thuoc thuoc) {
        this.thuoc = thuoc;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.doiTra);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ChiTietDoiTra other = (ChiTietDoiTra) obj;
        return Objects.equals(this.doiTra, other.doiTra);
    }

    @Override
    public String toString() {
        return "ChiTietDoiTra{" + "doiTra=" + doiTra + ", thuoc=" + thuoc + ", soLuong=" + soLuong + ", donGia=" + donGia + '}';
    }

    public double getThanhTien() {
        return this.getSoLuong() * this.getDonGia();
    }

}
