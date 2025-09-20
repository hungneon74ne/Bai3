/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

class TaiLieu {
    private String maTL;
    private String nhaXB;
    private int soBanPH;

    public TaiLieu(String maTL, String nhaXB, int soBanPH) {
        this.maTL = maTL;
        this.nhaXB = nhaXB;
        this.soBanPH = soBanPH;
    }

    public String getMaTL() { return maTL; }
    public String getNhaXB() { return nhaXB; }
    public int getSoBanPH() { return soBanPH; }

    public void hienThi() {
        System.out.println("Ma TL: " + maTL +
                           ", Nha XB: " + nhaXB +
                           ", So ban PH: " + soBanPH);
    }
}
