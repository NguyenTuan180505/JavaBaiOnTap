/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai9;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc_247 = new Scanner(System.in);
	QuanLy ql_247 = new QuanLy();
	ql_247.nhapDanhSach(sc_247);
	System.out.println("Danh sach sinh vien tra sach vao cuoi thang:");
	ql_247.hienThiDanhSachTraCuoiThang();
    
    }
}
