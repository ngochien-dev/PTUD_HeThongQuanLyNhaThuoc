package entities;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Random;

public class KhuyenMai {

    private String idKM;
    private String tenKhuyenMai;
    private String loaiKhuyenMai;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private BigDecimal giamGia;
    private String hangMucApDung;
    private String tinhTrang;

    public static String generateIdKM() {
        Random random = new Random();
        int randomNumber = random.nextInt(999999); // Tạo số ngẫu nhiên từ 0 đến 999999
        return String.format("KM%06d", randomNumber); // Định dạng thành "KMXXXXXX"
    }

    // Enum tình trạng khuyến mãi
    public enum TinhTrangKM {
        DANGCHAY("Đang chạy"),
        KETTHUC("Kết thúc"),
        CHOBATDAU("Chờ bắt đầu");

        private String value;

        TinhTrangKM(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public static TinhTrangKM fromString(String value) {
            for (TinhTrangKM t : TinhTrangKM.values()) {
                if (t.getValue().equalsIgnoreCase(value)) {
                    return t;
                }
            }
            return DANGCHAY;  // Default if no match
        }

    }

    // Constructor
    public KhuyenMai(String idKM, String tenKhuyenMai, String loaiKhuyenMai, Date ngayBatDau, Date ngayKetThuc, BigDecimal giamGia, String hangMucApDung) {
        if (idKM == null || idKM.isEmpty()) {  // Nếu idKM chưa được truyền vào, tạo ngẫu nhiên
            this.idKM = generateIdKM();
        } else {
            this.idKM = idKM;
        }
        this.tenKhuyenMai = tenKhuyenMai;
        this.loaiKhuyenMai = loaiKhuyenMai;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.giamGia = giamGia;
        this.hangMucApDung = hangMucApDung;
        // TinhTrang sẽ được tính toán sau khi khuyến mãi được tạo
        this.tinhTrang = calculateTinhTrang();
    }

    // Phương thức tính toán tinhTrang
    public String calculateTinhTrang() {
        long currentTime = new java.util.Date().getTime();
        if (this.ngayBatDau.after(new Date(currentTime))) {
            return "Chờ bắt đầu";  // Nếu ngày bắt đầu trong tương lai
        } else if (this.ngayBatDau.before(new Date(currentTime)) && this.ngayKetThuc.after(new Date(currentTime))) {
            return "Đang chạy";  // Nếu đang trong khoảng ngày bắt đầu và kết thúc
        } else {
            return "Kết thúc";  // Nếu ngày kết thúc đã qua
        }
    }

    // Getter and Setter methods
    public String getIdKM() {
        return idKM;
    }

    public void setIdKM(String idKM) {
        this.idKM = idKM;
    }

    public String getTenKhuyenMai() {
        return tenKhuyenMai;
    }

    public void setTenKhuyenMai(String tenKhuyenMai) {
        this.tenKhuyenMai = tenKhuyenMai;
    }

    public String getLoaiKhuyenMai() {
        return loaiKhuyenMai;
    }

    public void setLoaiKhuyenMai(String loaiKhuyenMai) {
        this.loaiKhuyenMai = loaiKhuyenMai;
    }

    public Date getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(Date ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Date getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(Date ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public BigDecimal getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(BigDecimal giamGia) {
        this.giamGia = giamGia;
    }
    
    public String getHangMucApDung() {
        return hangMucApDung;
    }

    public void setHangMucApDung(String hangMucApDung) {
        this.hangMucApDung = hangMucApDung;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public String toString() {
        return tenKhuyenMai;
    }
}
