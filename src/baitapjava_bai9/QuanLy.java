package baitapjava_bai9;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	private ArrayList<TheMuon> ds_247;

	public QuanLy() {
		ds_247 = new ArrayList<TheMuon>(10);
	}

	// ham them the muon vao danh sach
	public void themTheMuon(TheMuon theMuon) {
		ds_247.add(theMuon);
	}

	// ham nhap vao danh sach
	public void nhapDanhSach(Scanner sc) {
		TheMuon theMuon;

		System.out.print("Nhap vao so luong the muon: ");
		int n = sc.nextInt();
		sc.nextLine();

		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("The muon thu " + (i + 1) + " la:");
			theMuon = new TheMuon();
			theMuon.nhapThongTin(sc);
			themTheMuon(theMuon);
		}
	}

	// ham hien thi danh sach
	public void hienThiDanhSachTraCuoiThang() {
		for (TheMuon the : ds_247) {
			if (the.getHanTra_247().getDate() == 31 || the.getHanTra_247().getDate() == 30) {
				the.hienThiThongTin();
			}
		}
	}
}
