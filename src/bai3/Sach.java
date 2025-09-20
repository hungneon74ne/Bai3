/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;
class Sach extends TaiLieu {
    private String tacGia;
    private int soTrang;

    public Sach(String maTL, String nhaXB, int soBanPH, String tacGia, int soTrang) {
        super(maTL, nhaXB, soBanPH);
        this.tacGia = tacGia;
        this.soTrang = soTrang;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Tac gia: " + tacGia + ", So trang: " + soTrang);
    }
}
