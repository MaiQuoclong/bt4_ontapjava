/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt4_ontapjava;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc227 = new Scanner(System.in);
        TuyenSinh ts227 = new TuyenSinh();

        ts227.nhapDanhSach(sc227);
        ts227.hienThiTatCa();

        System.out.print("Nhap SBD can tim: ");
        String sbd227 = sc227.nextLine();
        ts227.timKiemTheoSBD(sbd227);
    }
}

