package entities;

import java.util.Date;
import java.util.Objects;

/**
 *
 * @author lexua
 */
public class KhachHang {

    private String id;
    private String hoTen;
    private String sdt;
    private String gioiTinh;
    private Date ngayThamGia;
    private String hangMuc;
    private double tongChiTieu;

    public KhachHang() {
    }

    public KhachHang(String id) {
        this.id = id;
    }

    public KhachHang(String id, String hoTen, String sdt, String gioiTinh, Date ngayThamGia, String hangMuc, double tongChiTieu) {
        this.id = id;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.gioiTinh = gioiTinh;
        this.ngayThamGia = ngayThamGia;

        // Kiểm tra xem giá trị của hangMuc có hợp lệ không
        if (HangMuc.isValid(hangMuc)) {
            this.hangMuc = hangMuc;
        } else {
            throw new IllegalArgumentException("Hạng mức không hợp lệ. Chỉ có thể là 'Bạc', 'Vàng', hoặc 'Kim Cương'.");
        }

        this.tongChiTieu = tongChiTieu;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public Date getNgayThamGia() {
        return ngayThamGia;
    }

    public void setNgayThamGia(Date ngayThamGia) {
        this.ngayThamGia = ngayThamGia;
    }

    public String getHangMuc() {
        return hangMuc;
    }

    public void setHangMuc(String hangMuc) {
        this.hangMuc = hangMuc;
    }

    public double getTongChiTieu() {
        return tongChiTieu;
    }

    public void setTongChiTieu(double tongChiTieu) {
        this.tongChiTieu = tongChiTieu;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + Objects.hashCode(this.id);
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
        final KhachHang other = (KhachHang) obj;
        return true;
    }

    @Override
    public String toString() {
        return hoTen;
    }

    public enum HangMuc {
    BAC("Bạc"),
    VANG("Vàng"),
    KIM_CUONG("Kim Cương");

    private String value;

    HangMuc(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static boolean isValid(String value) {
        for (HangMuc h : values()) {
            if (h.getValue().equalsIgnoreCase(value)) {
                return true;
            }
        }
        return false;
    }
}

}
