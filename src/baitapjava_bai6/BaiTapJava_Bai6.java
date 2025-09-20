/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai6;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc_247 = new Scanner(System.in);
        KhachSan ql_247 = new KhachSan();
	ql_247.nhapDanhSach(sc_247);
	System.out.print("Nhap cmnd cua khach tro can tinh tien: ");
	int cmnd = sc_247.nextInt();
	System.out.println("==> Tong tien la: " + ql_247.tinhTien(cmnd));;
    }
    
}
