/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;

import java.text.ParseException;

/**
 *
 * @author LOQ
 */
public class Sach extends TaiLieu{
    private String TenTacGia_247;
    private int SoTrang_247;

    public Sach(String TenTacGia_247, int SoTrang_247, String MaTaiLieu_247, String TenNhaXuatBan_247, int SoBanPhatHang_247) {
        super(MaTaiLieu_247, TenNhaXuatBan_247, SoBanPhatHang_247);
        this.TenTacGia_247 = TenTacGia_247;
        this.SoTrang_247 = SoTrang_247;
    }

    public Sach() {
    }

    public String getTenTacGia_247() {
        return TenTacGia_247;
    }

    public void setTenTacGia_247(String TenTacGia_247) {
        this.TenTacGia_247 = TenTacGia_247;
    }

    public int getSoTrang_247() {
        return SoTrang_247;
    }

    public void setSoTrang_247(int SoTrang_247) {
        this.SoTrang_247 = SoTrang_247;
    }

    @Override
    public void Nhap(){
	super.Nhap();
        sc.nextLine();
	System.out.print("\tNhap tac gia: ");
	TenTacGia_247 = sc.nextLine();
	System.out.print("\tNhap so trang: ");
	SoTrang_247 = sc.nextInt();
	sc.nextLine();
	}

    @Override
	public void HienThiThongTin() {
	super.HienThiThongTin();
	System.out.println("\ttac gia: " + TenTacGia_247);
	System.out.println("\tSo trang: " + SoTrang_247);
	}

     
}
