/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai5;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc_247 = new Scanner(System.in);
        KhuPho qlkp_247 = new KhuPho();
	qlkp_247.nhapDanhSach(sc_247);
	System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
	qlkp_247.timKiemThongTin();
    }
    
}
