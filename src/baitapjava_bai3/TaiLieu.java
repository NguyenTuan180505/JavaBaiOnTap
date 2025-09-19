/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class TaiLieu {
    protected String MaTaiLieu_247;
    protected String TenNhaXuatBan_247;
    protected int SoBanPhatHang_247;
    protected Scanner sc=new Scanner(System.in);
    public TaiLieu(String MaTaiLieu_247, String TenNhaXuatBan_247, int SoBanPhatHang_247) {
        this.MaTaiLieu_247 = MaTaiLieu_247;
        this.TenNhaXuatBan_247 = TenNhaXuatBan_247;
        this.SoBanPhatHang_247 = SoBanPhatHang_247;
    }
    
    public TaiLieu() {
    }

    public String getMaTaiLieu_247() {
        return MaTaiLieu_247;
    }

    public void setMaTaiLieu_247(String MaTaiLieu_247) {
        this.MaTaiLieu_247 = MaTaiLieu_247;
    }

    public String getTenNhaXuatBan_247() {
        return TenNhaXuatBan_247;
    }

    public void setTenNhaXuatBan_247(String TenNhaXuatBan_247) {
        this.TenNhaXuatBan_247 = TenNhaXuatBan_247;
    }

    public int getSoBanPhatHang_247() {
        return SoBanPhatHang_247;
    }

    public void setSoBanPhatHang_247(int SoBanPhatHang_247) {
        this.SoBanPhatHang_247 = SoBanPhatHang_247;
    }
    
    public void Nhap()
    {
        System.out.println("Nhap Ma tai lieu :");
       this.MaTaiLieu_247=sc.nextLine();
        System.out.println("Nhap ten nha xuat ban :");
        this.TenNhaXuatBan_247=sc.nextLine();
        System.out.println("Nhap So ban phat hanh :");
        this.SoBanPhatHang_247=sc.nextInt();
     }
    public void HienThiThongTin() {
    System.out.println(" THÔNG TIN TAI LIEU ");
    System.out.println("Ma Tai Lieu   : " + this.MaTaiLieu_247);
    System.out.println("Ten nha xuat ban: " +this.TenNhaXuatBan_247);
    System.out.println("so ban phat hanh: " + this.SoBanPhatHang_247);
}
}
