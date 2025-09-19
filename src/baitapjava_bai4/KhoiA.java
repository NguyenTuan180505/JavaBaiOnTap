/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai4;

/**
 *
 * @author LOQ
 */
public class KhoiA extends ThiSinh{
    	private String mon1_247;
	private String mon2_247;
	private String mon3_247;

	public KhoiA() {

	}
	public KhoiA(String mon1_247, String mon2_247, String mon3_247) {
		this.mon1_247 = mon1_247;
		this.mon2_247 = mon2_247;
		this.mon3_247 = mon3_247;
	}

	public void nhapThongTin() {
		super.nhapThongTin();
		System.out.print("\tNhap mon 1: ");
		mon1_247 = sc.nextLine();
		System.out.print("\tNhap mon 2: ");
		mon2_247 = sc.nextLine();
		System.out.print("\tNhap mon 3: ");
		mon3_247 = sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTo hop mon thi: " + mon1_247 + " - " + mon2_247 + " - " + mon3_247);
	}
}
