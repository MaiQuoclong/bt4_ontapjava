/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt4_ontapjava;

import java.util.*;

public class TuyenSinh {
    private List<ThiSinh> danhSach = new ArrayList<>();

    public void nhapDanhSach(Scanner sc) {
        System.out.print("Nhap so luong thi sinh: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Chon khoi (1-A, 2-B, 3-C): ");
            int loai = Integer.parseInt(sc.nextLine());
            ThiSinh ts = null;

            switch (loai) {
                case 1:
                    ts = new ThiSinhKhoiA();
                    break;
                case 2:
                    ts = new ThiSinhKhoiB();
                    break;
                case 3:
                    ts = new ThiSinhKhoiC();
                    break;
            }
            if (ts != null) {
                ts.nhap(sc);
                danhSach.add(ts);
            }
        }
    }

    public void hienThiTatCa() {
        for (ThiSinh ts : danhSach) {
            ts.hienThi();
        }
    }

    public void timKiemTheoSBD(String sbd) {
        for (ThiSinh ts : danhSach) {
            if (ts.getSoBaoDanh().equalsIgnoreCase(sbd)) {
                ts.hienThi();
                return;
            }
        }
        System.out.println("Khong tim thay thi sinh voi SBD: " + sbd);
    }
}

