/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.util.Date;

/**
 *
 * @author LOQ
 */
public class NhanVien extends CanBo{
    private String CongViec_247;

    public String getCongViec_247() {
        return CongViec_247;
    }

    public void setCongViec_247(String CongViec_247) {
        this.CongViec_247 = CongViec_247;
    }



    public NhanVien(String HoTen, Date ngaySinh, boolean  gioiTinh, String diaChi) {
        super(HoTen, ngaySinh, gioiTinh, diaChi);
    }

    public NhanVien() {
    }
    @Override
     public void Nhap() throws ParseException{
        super.Nhap();
        System.out.println("Cong viec:");
        this.CongViec_247=sc_247.nextLine();
    }
    @Override
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Cong viec:"+this.CongViec_247);
    }
}
