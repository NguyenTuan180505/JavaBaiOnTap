package baitapjava_bai9;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {
	// thuoc tinh
	private int soMuon_247;
	private Date ngayMuon_247;
	private Date hanTra_247;
	private String soHieu_247;

	public TheMuon() {

	}

    public int getSoMuon_247() {
        return soMuon_247;
    }

    public void setSoMuon_247(int soMuon_247) {
        this.soMuon_247 = soMuon_247;
    }

    public Date getNgayMuon_247() {
        return ngayMuon_247;
    }

    public void setNgayMuon_247(Date ngayMuon_247) {
        this.ngayMuon_247 = ngayMuon_247;
    }

    public Date getHanTra_247() {
        return hanTra_247;
    }

    public void setHanTra_247(Date hanTra_247) {
        this.hanTra_247 = hanTra_247;
    }

    public String getSoHieu_247() {
        return soHieu_247;
    }

    public void setSoHieu_247(String soHieu_247) {
        this.soHieu_247 = soHieu_247;
    }
        

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so muon: ");
		soMuon_247 = sc.nextInt();
		sc.nextLine();

		System.out.print("\tNhap ngay muon: ");
		String strNgayMuon = sc.nextLine();
		ngayMuon_247 = strToDate(strNgayMuon);

		String strNgayTra = "31-12-2020";
		hanTra_247 = strToDate(strNgayTra);

		System.out.println("\tNhap so hieu: ");
		soHieu_247 = sc.nextLine();
	}

	private Date strToDate(String strNgayMuon) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd-/MM/yyyy");

		try {
			date = sdf.parse(strNgayMuon);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo phieu muon: " + soMuon_247);
		System.out.println("\tNgay muon: " + ngayMuon_247);
		System.out.println("\tHan tra: " + hanTra_247);
		System.out.println("\tSo hieu: " + soHieu_247);
	}

}
