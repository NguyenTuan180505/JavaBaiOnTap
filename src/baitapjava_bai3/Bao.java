/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LOQ
 */
public class Bao extends TaiLieu{
    private Date NgayPhatHang_247;

    public Bao(String MaTaiLieu_247, String TenNhaXuatBan_247, int SoBanPhatHang_247) {
        super(MaTaiLieu_247, TenNhaXuatBan_247, SoBanPhatHang_247);
    }

    

    public Bao() {
    }

    public Date getNgayPhatHang_247() {
        return NgayPhatHang_247;
    }

    public void setNgayPhatHang_247(Date NgayPhatHang_247) {
        this.NgayPhatHang_247 = NgayPhatHang_247;
    }


    @Override
    public void Nhap(){
	super.Nhap();
        sc.nextLine();
        System.out.print("Nhập ngày (dd/MM/yyyy): ");
        String input = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            this.NgayPhatHang_247 = sdf.parse(input);
        } catch (ParseException ex) {
            Logger.getLogger(Bao.class.getName()).log(Level.SEVERE, null, ex);
        }
	}

    @Override
	public void HienThiThongTin() {
	super.HienThiThongTin();
	System.out.println("\tNgay phat hanh: " + NgayPhatHang_247.toString());
	}
    
}
