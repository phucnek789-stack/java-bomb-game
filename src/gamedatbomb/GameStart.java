/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedatbomb;

/**
 *
 * @author Phupham
 */
public class GameStart {
    public static void main(String[] args) {
        NhanVat nv1 = new NhanVat("Monkey D. Luffy");
        NhanVat nv2 = new NhanVat("Itadori Yuji");
        NhanVat nv3 = new NhanVat("Midoriya Izuku");
        NhanVat nv4 = new NhanVat("Reyna");
        
        QLNhanVat qlnv = new QLNhanVat();
        
        System.out.println("=====TAO DS CAC NHAN VAT=====");
        qlnv.themNV(nv1, nv2, nv3, nv4);
        qlnv.hienThi();
        
        System.out.println("=====THEM VAT PHAM CHO NHAN VAT=====");
        VatPham vp1 = new VPTangLuotChoi(3);
        VatPham vp2 = new VPTangMau(50);
        VatPham vp3 = new VPTangMau(100);
        VatPham vp4 = new VPTangLuotChoi(6);
        nv1.anVatPham(vp1);
        nv1.anVatPham(vp3);
        nv2.anVatPham(vp3);
        nv3.anVatPham(vp4);
        nv4.anVatPham(vp1);
        nv4.anVatPham(vp2);
        nv4.anVatPham(vp3);
        qlnv.hienThi();
        
        System.out.println("=====THONG TIN NHAN VAT VA VAT PHAM VUA HO=====");
        qlnv.hienThi();
        
        System.out.println("=====TONG SO LUOT CHOI CUA NHAN VAT THEO MA=====");
        System.out.printf("Tong so luot choi: %d\n", qlnv.demSoLuotChoi(4));
        qlnv.hienThi();
        
        System.out.println("=====SAP XEP GIAM DAN CAC NV THEO SO LUONG VP=====");
        qlnv.sapXep();
        qlnv.hienThi();
    }
}
