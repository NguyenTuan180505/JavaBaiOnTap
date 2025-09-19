/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bt1;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class PhanSo {
    private int tuSo_247;
    private int mauSo_247;

    public PhanSo(int tuSo, int mauSo) {
        this.tuSo_247 = tuSo;
        this.mauSo_247 = mauSo;
    }
    
    public PhanSo() {
    }
    
     public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tử số: ");
        tuSo_247 = sc.nextInt();
        do {
            System.out.print("Nhập mẫu số (≠ 0): ");
            mauSo_247 = sc.nextInt();
            if (mauSo_247 == 0) {
                System.out.println("Mẫu số phải khác 0! Vui lòng nhập lại.");
            }
        } while (mauSo_247 == 0);
    }
     public void in() {
        if (mauSo_247 == 1) {
            System.out.println(tuSo_247);
        } else if (mauSo_247 == -1) {
            System.out.println(-tuSo_247);
        } else {
            System.out.println(tuSo_247 + "/" + mauSo_247);
        }
    }
    public PhanSo Cong(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_247 * ps2.mauSo_247 + ps1.mauSo_247 * ps2.tuSo_247;
        int mau = ps1.mauSo_247* ps2.mauSo_247;

        return new PhanSo(tu, mau);
    }
    
    public PhanSo Tru(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_247 * ps2.mauSo_247 - ps1.mauSo_247 * ps2.tuSo_247;
        int mau = ps1.mauSo_247 * ps2.mauSo_247;
         
        return new PhanSo(tu, mau);
    }
    public PhanSo Nhan(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_247 * ps2.tuSo_247;
        int mau = ps1.mauSo_247 * ps2.mauSo_247;
         
        return new PhanSo(tu, mau);
    }   
    public PhanSo Chia(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_247 * ps2.mauSo_247;
        int mau = ps1.mauSo_247 * ps2.tuSo_247;
         
        return new PhanSo(tu, mau);
    }
    
    public int USCLN(int a , int b){
        a = Math.abs(a);
    b = Math.abs(b);

    if (a == 0) return b;
    if (b == 0) return a;

        if(a == b ){
            return a;
        }
        else                                                                                
            if(a > b)
                return USCLN(a-b, b);
            else
                return USCLN(a, b-a);
                
    }
    
    public PhanSo ToiGianPhanSo(PhanSo ps){
        int tu = ps.tuSo_247/USCLN(ps.tuSo_247, ps.mauSo_247);
        int mau = ps.mauSo_247/USCLN(ps.tuSo_247, ps.mauSo_247);
        return new PhanSo(tu, mau);
    }
    
    public boolean KiemTraToiGianPhanSo(PhanSo ps) {
    PhanSo tg = ToiGianPhanSo(ps);
    return ps.tuSo_247 == tg.tuSo_247 && ps.mauSo_247 == tg.mauSo_247;
}

}
