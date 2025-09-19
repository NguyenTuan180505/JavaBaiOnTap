/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;


/**
 *
 * @author LOQ
 */
public class TapChi extends TaiLieu{
    private String SoPhatHang_247;
    private int ThangPhatHang_247;

    public TapChi(String MaTaiLieu_247, String TenNhaXuatBan_247, int SoBanPhatHang_247) {
        super(MaTaiLieu_247, TenNhaXuatBan_247, SoBanPhatHang_247);
    }


    public TapChi() {
    }

    public String getSoPhatHang_247() {
        return SoPhatHang_247;
    }

    public void setSoPhatHang_247(String SoPhatHang_247) {
        this.SoPhatHang_247 = SoPhatHang_247;
    }

    public int getThangPhatHang_247() {
        return ThangPhatHang_247;
    }

    public void setThangPhatHang_247(int ThangPhatHang_247) {
        this.ThangPhatHang_247 = ThangPhatHang_247;
    }

    @Override
  public void Nhap() {
	super.Nhap();
        sc.nextLine();
	System.out.print("\tNhap so phat hanh: ");
	SoPhatHang_247 = sc.nextLine();
	System.out.print("\tNhap thang phat hanh: ");
	ThangPhatHang_247 = sc.nextInt();
	sc.nextLine();
	}

    @Override
	public void HienThiThongTin() {
	super.HienThiThongTin();
	System.out.println("\tSo phat hanh: " +SoPhatHang_247);
	System.out.println("\tThang phat hanh: " + ThangPhatHang_247);
	}
    
    
}
