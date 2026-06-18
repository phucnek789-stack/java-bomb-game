/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedatbomb;

/**
 *
 * @author Phupham
 */
public class VPTangLuotChoi extends VatPham{
    private static int dem;
    private int soLuotTang;

    public VPTangLuotChoi(int soLuotTang) {
        this.maVP = String.format("A%02d", ++dem);
        this.soLuotTang = soLuotTang;
    }

    @Override
    public void hienThi() {
        super.hienThi(); 
        System.out.printf("So luot tang: %d\n", this.soLuotTang);
    }


    /**
     * @return the soLuotTang
     */
    public int getSoLuotTang() {
        return soLuotTang;
    }

    /**
     * @param soLuotTang the soLuotTang to set
     */
    public void setSoLuotTang(int soLuotTang) {
        this.soLuotTang = soLuotTang;
    }
}
