package baitapjava_bai6;

import java.util.Date;
import java.util.Scanner;

public class KhachTro extends Nguoi {
	// thuoc tinh
	private int soNgayTro_247;
	private String loaiPhong_247;
	private double giaPhong_247;

	public KhachTro() {

	}

	public KhachTro(String hoTen, int CMND, int soNgayTro, String loaiPhong, double giaPhong) {
		this.hoTen_247 = hoTen;
		this.CMND_247 = CMND;
		this.soNgayTro_247 = soNgayTro;
		this.loaiPhong_247 = loaiPhong;
		this.giaPhong_247 = giaPhong;
	}

    public int getSoNgayTro_247() {
        return soNgayTro_247;
    }

    public void setSoNgayTro_247(int soNgayTro_247) {
        this.soNgayTro_247 = soNgayTro_247;
    }

    public String getLoaiPhong_247() {
        return loaiPhong_247;
    }

    public void setLoaiPhong_247(String loaiPhong_247) {
        this.loaiPhong_247 = loaiPhong_247;
    }

    public double getGiaPhong_247() {
        return giaPhong_247;
    }

    public void setGiaPhong_247(double giaPhong_247) {
        this.giaPhong_247 = giaPhong_247;
    }

        
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro_247 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong_247 = sc.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong_247 = sc.nextDouble();
		sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo ngay tro: " + soNgayTro_247);
		System.out.println("\tLoai phong: " + loaiPhong_247);
		System.out.println("\tGia phong: " + giaPhong_247);
	}
}
