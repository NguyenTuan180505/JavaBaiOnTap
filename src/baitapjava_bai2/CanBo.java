/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class CanBo {
    protected String HoTen_247;
    protected Date ngaySinh_247;
    protected boolean gioiTinh_247;
    protected String diaChi_247;   

    public String getHoTen() {
        return HoTen_247;
    }

    public void setHoTen(String HoTen) {
        this.HoTen_247 = HoTen;
    }

    public Date getNgaySinh() {
        return ngaySinh_247;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh_247 = ngaySinh;
    }

    public boolean getGioiTinh() {
        return gioiTinh_247;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh_247 = gioiTinh;
    }

    public String getDiaChi() {
        return diaChi_247;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi_247 = diaChi;
    }
    public Scanner sc_247=new Scanner(System.in);


    public CanBo(String HoTen, Date ngaySinh, boolean gioiTinh, String diaChi) {
        this.HoTen_247 = HoTen;
        this.ngaySinh_247 = ngaySinh;
        this.gioiTinh_247 = gioiTinh;
        this.diaChi_247 = diaChi;
    }

    public CanBo() {
    }
    public void Nhap() throws ParseException
    {
        System.out.println("Nhap ho Ten :");
        this.HoTen_247 =sc_247.nextLine();
        
        System.out.print("Nhập ngày (dd/MM/yyyy): ");
        String input = sc_247.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        this.ngaySinh_247 = sdf.parse(input);
        System.out.println("gioi tinh (True:nam, false: Nu):");
        this.gioiTinh_247=sc_247.nextBoolean();
        sc_247.nextLine();
        System.out.println("Nhap dia chi :");
        this.diaChi_247 =sc_247.nextLine();
     }
    public void HienThiThongTin() {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    System.out.println(" THÔNG TIN CÁN BỘ ");
    System.out.println("Họ tên   : " + this.HoTen_247);
    System.out.println("Ngày sinh: " + (this.ngaySinh_247 != null ? sdf.format(this.ngaySinh_247) : "Chưa nhập"));
    System.out.println("Giới tính: " + (this.gioiTinh_247 ? "Nam" : "Nữ"));
    System.out.println("Địa chỉ  : " + this.diaChi_247);
}


}
