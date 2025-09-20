package baitapjava_bai7;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	protected String hoTen_247;
	protected Date ngaySinh_247;
	protected String queQuan_247;

	public Nguoi() {

	}

	public Nguoi(String hoTen, Date ngaySinh, String queQuan) {
		this.hoTen_247 = hoTen;
		this.ngaySinh_247 = ngaySinh;
		this.queQuan_247 = queQuan;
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

    public String getQueQuan_247() {
        return queQuan_247;
    }

    public void setQueQuan_247(String queQuan_247) {
        this.queQuan_247 = queQuan_247;
    }

        

	public void nhapThongTin(Scanner sc) {
                sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen_247 = sc.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_247 = strToDate(strDate);

		System.out.print("\tNhap que quan: ");
		queQuan_247 = sc.nextLine();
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
		System.out.println("\tNgay sinh: " + ngaySinh_247);
		System.out.println("\tQue quan: " + queQuan_247);
	}


}
