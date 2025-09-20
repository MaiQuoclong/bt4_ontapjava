/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt4_ontapjava;

import java.util.Scanner;

public class ThiSinh {
    protected String soBaoDanh;
    protected String hoTen;
    protected String diaChi;
    protected String uuTien;

    public ThiSinh() {}

    public ThiSinh(String soBaoDanh, String hoTen, String diaChi, String uuTien) {
        this.soBaoDanh = soBaoDanh;
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.uuTien = uuTien;
    }

    public void nhap(Scanner sc) {
        System.out.print("Nhap so bao danh: ");
        soBaoDanh = sc.nextLine();
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        diaChi = sc.nextLine();
        System.out.print("Nhap khu vuc uu tien: ");
        uuTien = sc.nextLine();
    }

    public void hienThi() {
        System.out.println("SBD: " + soBaoDanh + ", Ho ten: " + hoTen +
                           ", Dia chi: " + diaChi + ", Uu tien: " + uuTien);
    }

    public String getSoBaoDanh() {
        return soBaoDanh;
    }
}

