/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai4;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class ThiSinh {

	protected int soBD_247;
	protected String hoTen_247;
	protected String diaChi_247;
	protected String dienUuTien_247;
        protected Scanner sc=new Scanner(System.in);

	public ThiSinh() {

	}

        public ThiSinh(int soBD_247, String hoTen_247, String diaChi_247, String dienUuTien_247) {
            this.soBD_247 = soBD_247;
            this.hoTen_247 = hoTen_247;
            this.diaChi_247 = diaChi_247;
            this.dienUuTien_247 = dienUuTien_247;
        }

    public int getSoBD_247() {
        return soBD_247;
    }

    public void setSoBD_247(int soBD_247) {
        this.soBD_247 = soBD_247;
    }

    public String getHoTen_247() {
        return hoTen_247;
    }

    public void setHoTen_247(String hoTen_247) {
        this.hoTen_247 = hoTen_247;
    }

    public String getDiaChi_247() {
        return diaChi_247;
    }

    public void setDiaChi_247(String diaChi_247) {
        this.diaChi_247 = diaChi_247;
    }

    public String getDienUuTien_247() {
        return dienUuTien_247;
    }

    public void setDienUuTien_247(String dienUuTien_247) {
        this.dienUuTien_247 = dienUuTien_247;
    }


        public Scanner getSc() {
            return sc;
        }

        public void setSc(Scanner sc) {
            this.sc = sc;
        }



	public void nhapThongTin() {
		System.out.print("\tNhap so bao danh: ");
		soBD_247 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen_247 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_247 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien_247 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD_247);
		System.out.println("\tHo ten: " + hoTen_247);
		System.out.println("\tDia chi: " + diaChi_247);
		System.out.println("\tDien uu tien: " + dienUuTien_247);
	}

}
