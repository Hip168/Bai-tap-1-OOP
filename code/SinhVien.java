public class SinhVien {
    private String maSv;
    private String hoTen;
    private int tuoi;

    private static int soLuong = 0;

    public void setThongTin(String maSv, String hoTen, int tuoi) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        soLuong++;
    }

    public void hienThiThongTin() {
        System.out.println("Mã SV: " + maSv);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Tuổi: " + tuoi);
        System.out.println("---------------------------");
    }

    public static void hienThiSoLuong() {
        System.out.println("Tổng số sinh viên: " + soLuong);
    }

    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien();
        sv1.setThongTin("SV01", "Nguyen Van A", 20);

        SinhVien sv2 = new SinhVien();
        sv2.setThongTin("SV02", "Le Thi B", 21);

        SinhVien sv3 = new SinhVien();
        sv3.setThongTin("SV03", "Tran Van C", 22);

        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
        sv3.hienThiThongTin();

        SinhVien.hienThiSoLuong();
    }
}
