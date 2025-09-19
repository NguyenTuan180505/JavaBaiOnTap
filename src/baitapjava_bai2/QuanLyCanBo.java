/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class QuanLyCanBo {
    private ArrayList<CanBo> dscb_247;

    public QuanLyCanBo() {
        dscb_247=new ArrayList<CanBo>();
    }
   public void themCB(CanBo cb){
     dscb_247.add(cb);
   }
   public void nhapDanhSach(Scanner sc_247) throws ParseException {
		CanBo cb_247;
		System.out.print("Nhap vao so luong can bo: ");
		int n_247 = sc_247.nextInt();
		sc_247.nextLine();
		System.out.println("Nhap thong tin chi tiet:");
		for (int i = 0; i < n_247; i++) {
			System.out.println("Lan nhap thu " + (i + 1) + ":");
			System.out.print("Chon can bo (1:KySu; 2:NhanVien;3:CongNhan): ");
			int chon = sc_247.nextInt();
			sc_247.nextLine();
			cb_247 = new CanBo();
			switch (chon) {
			case 1:
				cb_247 = new KySu();
				break;
			case 2:
				cb_247 = new NhanVien();
				break;
			case 3:
				cb_247 = new CongNhan();
				break;

			default:
				cb_247 = new KySu();
				break;
			}

			cb_247.Nhap();
			themCB(cb_247);
		}
	}
   public void TimKiemTenCB(String Hoten){
    for(CanBo cb: dscb_247){
        if(Hoten.equals(cb.getHoTen())){
            cb.HienThiThongTin();
        }
    }
   }
}
