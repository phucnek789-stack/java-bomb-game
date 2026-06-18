/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedatbomb;

/**
 *
 * @author Phupham
 */
public abstract class VatPham {
    protected String maVP;

    public void hienThi(){
        System.out.printf("Ma vat pham: %s\n", this.maVP);
    }

    /**
     * @return the maVP
     */
    public String getMaVP() {
        return maVP;
    }

    /**
     * @param maVP the maVP to set
     */
    public void setMaVP(String maVP) {
        this.maVP = maVP;
    }
    
}
