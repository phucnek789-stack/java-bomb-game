/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedatbomb;

/**
 *
 * @author Phupham
 */
public class VPTangMau extends VatPham{
    private static int dem;
    private int soMauTang;

    public VPTangMau(int soMauTang) {
        this.maVP = String.format("B%02d", ++dem);
        this.soMauTang = soMauTang;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.printf("So mau tang: %d\n", this.soMauTang);
    }

    /**
     * @return the soMauTang
     */
    public int getSoMauTang() {
        return soMauTang;
    }

    /**
     * @param soMauTang the soMauTang to set
     */
    public void setSoMauTang(int soMauTang) {
        this.soMauTang = soMauTang;
    }
    
}
