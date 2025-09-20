package baitapjava_bai8;

import java.util.Scanner;

public class CBGV extends Nguoi {
	private double luongCung_247;
	private double thuon_247;
	private double phat_247;
	private double luongThucLinh_247;

	public CBGV() {

	}

    public double getLuongCung_247() {
        return luongCung_247;
    }

    public void setLuongCung_247(double luongCung_247) {
        this.luongCung_247 = luongCung_247;
    }

    public double getThuon_247() {
        return thuon_247;
    }

    public void setThuon_247(double thuon_247) {
        this.thuon_247 = thuon_247;
    }

    public double getPhat_247() {
        return phat_247;
    }

    public void setPhat_247(double phat_247) {
        this.phat_247 = phat_247;
    }

    public double getLuongThucLinh_247() {
        return luongThucLinh_247;
    }

    public void setLuongThucLinh_247(double luongThucLinh_247) {
        this.luongThucLinh_247 = luongThucLinh_247;
    }
        
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap luong cung: ");
		luongCung_247 = sc.nextDouble();
		sc.nextLine();

		System.out.print("\tNhap thuong: ");
		thuon_247 = sc.nextDouble();
		sc.nextLine();

		System.out.print("\tNhap phat: ");
		phat_247 = sc.nextDouble();
		sc.nextLine();

		// tinh luong
		luongThucLinh_247 = luongCung_247 + thuon_247 - phat_247;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLuong cung: " + luongCung_247);
		System.out.println("\tThuong: " + thuon_247);
		System.out.println("\tPhat: " + phat_247);
		System.out.println("\tLuong thuc linh: " + luongThucLinh_247);
	}

}
