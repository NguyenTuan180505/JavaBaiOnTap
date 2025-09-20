/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai7;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai7 {
    public static void main(String[] args) {
        Scanner sc_247=new Scanner(System.in);	
	QLHS list_247=new QLHS();
	list_247.nhapDanhSachHS(sc_247);
	System.out.print("Nhung hoc sinh sinh nam 1985 va que Thai Nguyen la:");
	list_247.timKiemThongTin(1985, "Thai Nguyen");
	System.out.println("Nhung hoc sinh hoc lop 10A1 la:");
	list_247.timKiemThongTin("10A1");
    }
    
}
