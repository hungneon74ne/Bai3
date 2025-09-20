/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;
class TapChi extends TaiLieu {
    private int soPH;
    private int thangPH;

    public TapChi(String maTL, String nhaXB, int soBanPH, int soPH, int thangPH) {
        super(maTL, nhaXB, soBanPH);
        this.soPH = soPH;
        this.thangPH = thangPH;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("So PH: " + soPH + ", Thang PH: " + thangPH);
    }
}