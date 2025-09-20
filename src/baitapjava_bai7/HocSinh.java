package baitapjava_bai7;

import java.util.Date;
import java.util.Scanner;

public class HocSinh extends Nguoi {
	private String lop_247;
	private String khoHoc_247;
	private String kyHoc_247;

	public HocSinh() {

	}

	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen_247 = hoTen;
		this.lop_247 = lop;
		this.khoHoc_247 = khoaHoc;
		this.kyHoc_247 = kyHoc;
	}

    public String getLop_247() {
        return lop_247;
    }

    public void setLop_247(String lop_247) {
        this.lop_247 = lop_247;
    }

    public String getKhoHoc_247() {
        return khoHoc_247;
    }

    public void setKhoHoc_247(String khoHoc_247) {
        this.khoHoc_247 = khoHoc_247;
    }

    public String getKyHoc_247() {
        return kyHoc_247;
    }

    public void setKyHoc_247(String kyHoc_247) {
        this.kyHoc_247 = kyHoc_247;
    }

    public String getHoTen_247() {
        return hoTen_247;
    }

    public void setHoTen_247(String hoTen_247) {
        this.hoTen_247 = hoTen_247;
    }

    public Date getNgaySinh_247() {
        return ngaySinh_247;
    }

    public void setNgaySinh_247(Date ngaySinh_247) {
        this.ngaySinh_247 = ngaySinh_247;
    }

    public String getQueQuan_247() {
        return queQuan_247;
    }

    public void setQueQuan_247(String queQuan_247) {
        this.queQuan_247 = queQuan_247;
    }
        
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap lop: ");
		lop_247 = sc.nextLine();
		System.out.print("\tNhap khoa hoc: ");
		khoHoc_247 = sc.nextLine();
		System.out.print("\tNhap ky hoc: ");
		kyHoc_247 = sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tLop: " + lop_247);
		System.out.println("\tKhoa hoc: " + khoHoc_247);
		System.out.println("\tKy hoc: " + kyHoc_247);
	}
}
