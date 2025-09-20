package baitapjava_bai7;

import java.util.ArrayList;
import java.util.Scanner;

public class QLHS {
	private ArrayList<HocSinh> dshs_247;

	public QLHS() {
		dshs_247 = new ArrayList<HocSinh>(10);
	}

	public void themHS(HocSinh hs) {
		dshs_247.add(hs);
	}

	public void nhapDanhSachHS(Scanner sc) {
		HocSinh hs;

		System.out.print("Nhap vao so luong hoc sinh: ");
		int n = sc.nextInt();

		System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");

			hs = new HocSinh();
			hs.nhapThongTin(sc);

			themHS(hs);
		}
	}

	public void hienThiDanhSach() {
		int n = dshs_247.size();
		for (int i = 0; i < n; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");
			dshs_247.get(i).hienThiThongTin();
		}
	}

	public void timKiemThongTin(int nam, String que) {
		for (HocSinh hs : dshs_247) {
			if ((hs.getNgaySinh_247().getYear() + 1900 == nam) && (que.equals(hs.getQueQuan_247()))) {
				hs.hienThiThongTin();
			}
		}
	}

	public void timKiemThongTin(String lop) {
		for (HocSinh hs : dshs_247) {
			if (lop.equals(hs.getLop_247())) {
				hs.hienThiThongTin();
			}
		}
	}
}
