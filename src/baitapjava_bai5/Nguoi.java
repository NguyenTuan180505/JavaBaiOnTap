package baitapjava_bai5;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	private String hoTen_247;
	private Date ngaySinh_247;
	private String ngheNghiep_247;

	public Nguoi() {

	}

    public String getHoTen_247() {
        return hoTen_247;
    }

    public void setHoTen_247(String hoTen_247) {
        this.hoTen_247 = hoTen_247;
    }

    public Date getNgaySinh_247() {
        return ngaySinh_247;
    }

    public void setNgaySinh_247(Date ngaySinh_247) {
        this.ngaySinh_247 = ngaySinh_247;
    }

    public String getNgheNghiep_247() {
        return ngheNghiep_247;
    }

    public void setNgheNghiep_247(String ngheNghiep_247) {
        this.ngheNghiep_247 = ngheNghiep_247;
    }

        

	public Nguoi(String hoTen, Date ngaySinh, String ngheNghiep) {
		this.hoTen_247 = hoTen;
		this.ngaySinh_247 = ngaySinh;
		this.ngheNghiep_247 = ngheNghiep;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_247 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_247 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep_247 = sc.nextLine();
	}

	private Date strToDate(String strDate) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_247);
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh_247));
		System.out.println("\tNghe nghiep: " + ngheNghiep_247);
	}

	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		String strDate = sdf.format(date);

		return strDate;
	}

}
