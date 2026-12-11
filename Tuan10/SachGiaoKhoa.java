package Tuan10;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && (tinhTrang.equalsIgnoreCase("cu") || tinhTrang.equalsIgnoreCase("cũ"))) {
            return getSoLuong() * getDonGia() * 0.5;
        }
        return getSoLuong() * getDonGia();
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf(" | Loại: SGK (%-4s) | Thành tiền: %-12.1f%n", tinhTrang, tinhThanhTien());
    }
}