/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.Objects;

/**
 *
 * @author lexua
 */
public class SanPhamKhuyenMaiChiTiet {

    private KhuyenMai khuyenMai;
    private Thuoc thuoc;

    public SanPhamKhuyenMaiChiTiet() {
    }

    public SanPhamKhuyenMaiChiTiet(KhuyenMai khuyenMai, Thuoc thuoc) {
        this.khuyenMai = khuyenMai;
        this.thuoc = thuoc;
    }

    public SanPhamKhuyenMaiChiTiet(Thuoc thuoc) {
        this.thuoc = thuoc;
    }

    /**
     * @return the khuyenMai
     */
    public KhuyenMai getKhuyenMai() {
        return khuyenMai;
    }

    /**
     * @param khuyenMai the khuyenMai to set
     */
    public void setKhuyenMai(KhuyenMai khuyenMai) {
        this.khuyenMai = khuyenMai;
    }

    /**
     * @return the thuoc
     */
    public Thuoc getThuoc() {
        return thuoc;
    }

    /**
     * @param thuoc the thuoc to set
     */
    public void setThuoc(Thuoc thuoc) {
        this.thuoc = thuoc;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 11 * hash + Objects.hashCode(this.khuyenMai);
        hash = 11 * hash + Objects.hashCode(this.thuoc);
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
        final SanPhamKhuyenMaiChiTiet other = (SanPhamKhuyenMaiChiTiet) obj;
        if (!Objects.equals(this.khuyenMai, other.khuyenMai)) {
            return false;
        }
        return Objects.equals(this.thuoc, other.thuoc);
    }

    @Override
    public String toString() {
        return "SanPhamKhuyenMaiChiTiet{" + "khuyenMai=" + khuyenMai + ", thuoc=" + thuoc + '}';
    }

}
