package baitapjava_bai10;

import java.util.Scanner;

public class BienLai extends KhachHang {
	private int chiSoMoi_247;
	private int chiSoCu_247;
	private double tien_247;
	public BienLai() {

	}

	public BienLai(int chiSoMoi, int chiSoCu, double tien) {
		this.chiSoMoi_247 = chiSoMoi;
		this.chiSoCu_247 = chiSoCu;
		this.tien_247 = tien;
	}

	public BienLai(String tenChuHo, int chiSoMoi, int chiSoCu, double tien) {
		this.tenChuHo_247 = tenChuHo;
		this.chiSoMoi_247 = chiSoMoi;
		this.chiSoCu_247 = chiSoCu;
		this.tien_247 = tien;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi_247 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu_247 = sc.nextInt();
		sc.nextLine();
		tien_247 = (chiSoMoi_247 - chiSoCu_247) * 750;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi_247);
		System.out.println("\tChi so cu: " + chiSoCu_247);
		System.out.println("\tTien: : " + tien_247);
	}
}
