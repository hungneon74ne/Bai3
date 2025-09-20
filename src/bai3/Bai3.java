/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai3;

import java.util.Scanner;

/**
 *
 * @author LE VIET HUNG
 */
public class Bai3 {

  public static void main(String[] args) {
        QuanLySach qls_313 = new QuanLySach();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap tai lieu moi");
            System.out.println("2. Tim kiem theo loai");
            System.out.println("3. Tim kiem theo ma");
            System.out.println("4. Hien thi tat ca");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    qls_313.nhapTL_313();
                    break;
                case 2:
                    System.out.print("Nhap loai muon tim (sach/tap chi/bao): ");
                    String loai = sc.nextLine();
                    qls_313.timTheoLoai_313(loai);
                    break;
                case 3:
                    System.out.print("Nhap ma muon tim: ");
                    String ma = sc.nextLine();
                    qls_313.timTheoMa_313(ma);
                    break;
                case 4:
                    qls_313.hienThiDS_313();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
}
