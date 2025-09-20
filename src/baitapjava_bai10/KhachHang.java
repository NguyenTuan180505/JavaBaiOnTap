package baitapjava_bai10;

import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo_247;
	protected int soNha_247;
	protected String maCongTo_247;


	public KhachHang() {

	}

	public KhachHang(String tenChuHo, int soNha, String maCongTo) {
		this.tenChuHo_247 = tenChuHo;
		this.soNha_247 = soNha;
		this.maCongTo_247 = maCongTo;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo_247 = sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_247 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo_247 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo_247);
		System.out.println("\tSo nha: " + soNha_247);
		System.out.println("\tMa cong to: " + maCongTo_247);
	}
}
