/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;
class Bao extends TaiLieu {
    private String ngayPH;

    public Bao(String maTL, String nhaXB, int soBanPH, String ngayPH) {
        super(maTL, nhaXB, soBanPH);
        this.ngayPH = ngayPH;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Ngay PH: " + ngayPH);
    }
}