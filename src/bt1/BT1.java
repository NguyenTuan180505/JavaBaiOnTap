package bt1;

public class BT1 {
    public static void main(String[] args) {
        PhanSo ps1_247 = new PhanSo();
        PhanSo ps2_247 = new PhanSo();
        System.out.println("Nhập phân số thứ nhất:");
        ps1_247.nhap();
        System.out.println("Nhập phân số thứ hai:");
        ps2_247.nhap();
        System.out.print("Phân số 1: ");   
        ps1_247.in();
        System.out.print("Phân số 2: ");
        ps2_247.in();
        PhanSo tong = ps1_247.Cong(ps1_247, ps2_247);
        System.out.print("Tổng: ");
        tong.ToiGianPhanSo(tong).in();
        PhanSo hieu = ps1_247.Tru(ps1_247, ps2_247);
        System.out.print("Hiệu: ");
        hieu.ToiGianPhanSo(hieu).in();
        PhanSo tich = ps1_247.Nhan(ps1_247, ps2_247);
        System.out.print("Tích: ");
        tich.ToiGianPhanSo(tich).in();
        PhanSo thuong = ps1_247.Chia(ps1_247, ps2_247);
        System.out.print("Thương: ");
        thuong.ToiGianPhanSo(thuong).in();
        System.out.println("Phân số 1 " + (ps1_247.KiemTraToiGianPhanSo(ps1_247) ? "đã tối giản" : "chưa tối giản"));
        System.out.println("Phân số 2 " + (ps2_247.KiemTraToiGianPhanSo(ps2_247) ? "đã tối giản" : "chưa tối giản"));
    }
}
