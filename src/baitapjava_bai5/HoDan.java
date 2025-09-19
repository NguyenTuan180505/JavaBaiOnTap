package baitapjava_bai5;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
	private int soNguoi_247;
	private int soNha_247;
	private Nguoi[] list_247;

	public HoDan() {
		list_247 = new Nguoi[10];
	}

    public int getSoNguoi_247() {
        return soNguoi_247;
    }

    public void setSoNguoi_247(int soNguoi_247) {
        this.soNguoi_247 = soNguoi_247;
    }

    public int getSoNha_247() {
        return soNha_247;
    }

    public void setSoNha_247(int soNha_247) {
        this.soNha_247 = soNha_247;
    }

    public Nguoi[] getList_247() {
        return list_247;
    }

    public void setList_247(Nguoi[] list_247) {
        this.list_247 = list_247;
    }

           
	public HoDan(String hoTen, Date ngaySinh, String ngheNghiep, int soNguoi, int soNha) {
		super(hoTen, ngaySinh, ngheNghiep);
		this.soNguoi_247 = soNguoi;
		this.soNha_247 = soNha;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so nguoi: ");
		soNguoi_247 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_247 = sc.nextInt();
		sc.nextLine();
		System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi_247; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_247[i] = new Nguoi();
			list_247[i].nhapThongTin(sc);
		}
	}

	public void hienThiThongTin() {
		System.out.println("\tSo nguoi: " + soNguoi_247);
		System.out.println("\tSo nha: " + soNha_247);
		System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
		for (int i = 0; i < soNguoi_247; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_247[i].hienThiThongTin();
		}
	}

        
}
