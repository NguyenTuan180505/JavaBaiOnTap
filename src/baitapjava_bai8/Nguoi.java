package baitapjava_bai8;

import java.util.Scanner;

public class Nguoi {
	protected String hoTen_247;
	protected String ngaySinh_247;
	protected String queQuan_247;

	public Nguoi() {

	}

	public Nguoi(String hoTen, String ngaySinh, String queQuan) {
		this.hoTen_247 = hoTen;
		this.ngaySinh_247 = ngaySinh;
		this.queQuan_247 = queQuan;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_247 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_247 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan_247 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_247);
		System.out.println("\tNgay sinh: " + ngaySinh_247);
		System.out.println("\tQue quan: " + queQuan_247);
	}
}
