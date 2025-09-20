/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt4_ontapjava;

import java.util.Scanner;

public class ThiSinhKhoiC extends ThiSinh {
    private final String monThi = "Van, Su, Dia";

    public ThiSinhKhoiC() {
        super();
    }

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Khoi C - Mon thi: " + monThi);
    }
}

