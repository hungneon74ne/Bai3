/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

import java.util.ArrayList;
import java.util.Scanner;

class QuanLySach {
    private ArrayList<TaiLieu> danhSach_313 = new ArrayList<>();
    private Scanner sc_313 = new Scanner(System.in);

    // Nhap thong tin
    public void nhapTL_313() {
        System.out.println("Chon loai tai lieu (1-Sach, 2-Tap chi, 3-Bao): ");
        int loai = Integer.parseInt(sc_313.nextLine());

        System.out.print("Nhap ma tai lieu: ");
        String maTL = sc_313.nextLine();
        System.out.print("Nhap nha xuat ban: ");
        String nhaXB = sc_313.nextLine();
        System.out.print("Nhap so ban phat hanh: ");
        int soBan = Integer.parseInt(sc_313.nextLine());

        TaiLieu tl_313 = null;

        switch (loai) {
            case 1:
                System.out.print("Nhap tac gia: ");
                String tg = sc_313.nextLine();
                System.out.print("Nhap so trang: ");
                int st = Integer.parseInt(sc_313.nextLine());
                tl_313 = new Sach(maTL, nhaXB, soBan, tg, st);
                break;
            case 2:
                System.out.print("Nhap so phat hanh: ");
                int soPH = Integer.parseInt(sc_313.nextLine());
                System.out.print("Nhap thang phat hanh: ");
                int thang = Integer.parseInt(sc_313.nextLine());
                tl_313 = new TapChi(maTL, nhaXB, soBan, soPH, thang);
                break;
            case 3:
                System.out.print("Nhap ngay phat hanh: ");
                String ngay = sc_313.nextLine();
                tl_313 = new Bao(maTL, nhaXB, soBan, ngay);
                break;
            default:
                System.out.println("Loai khong hop le!");
                return;
        }

        danhSach_313.add(tl_313);
        System.out.println("Da them tai lieu!\n");
    }

    // Tim theo loai
    public void timTheoLoai_313(String loai) {
        for (TaiLieu tl : danhSach_313) {
            if ((loai.equalsIgnoreCase("sach") && tl instanceof Sach) ||
                (loai.equalsIgnoreCase("tap chi") && tl instanceof TapChi) ||
                (loai.equalsIgnoreCase("bao") && tl instanceof Bao)) {
                tl.hienThi();
                System.out.println("-----------------");
            }
        }
    }

    // Tim theo ma
    public void timTheoMa_313(String ma) {
        boolean found = false;
        for (TaiLieu tl : danhSach_313) {
            if (tl.getMaTL().equalsIgnoreCase(ma)) {
                tl.hienThi();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay tai lieu voi ma: " + ma);
        }
    }

    // Hien thi tat ca
    public void hienThiDS_313() {
        for (TaiLieu tl : danhSach_313) {
            tl.hienThi();
            System.out.println("-----------------");
        }
    }
}
