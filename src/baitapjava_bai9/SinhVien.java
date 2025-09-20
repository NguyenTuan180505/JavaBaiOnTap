package baitapjava_bai9;

import java.util.Scanner;

public class SinhVien {
	protected String hoTen_247;
	protected String maSV_247;
	protected String ngaySinh_247;
	protected String lop_247;

	public SinhVien() {

	}

	public SinhVien(String hoTen, String maSV, String ngaySinh, String lop) {
		this.hoTen_247 = hoTen;
		this.maSV_247 = maSV;
		this.ngaySinh_247 = ngaySinh;
		this.lop_247 = lop;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_247 = sc.nextLine();

		System.out.print("\tNhap ma sinh vien: ");
		maSV_247 = sc.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_247 = sc.nextLine();

		System.out.print("\tNhap lop: ");
		lop_247 = sc.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_247);
		System.out.println("\tNgay sinh: " + ngaySinh_247);
		System.out.println("\tMa sinh vien: " + maSV_247);
		System.out.println("\tLop: " + lop_247);
	}
}
