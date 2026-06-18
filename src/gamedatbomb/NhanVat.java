/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gamedatbomb;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Phupham
 */
public class NhanVat {
    private static int dem;
    private int maNV=++dem;
    private String tenNV;
    private List<VatPham> vp;

    public NhanVat(String tenNV) {
        this.tenNV = tenNV;
        this.vp = new ArrayList<>();
    }

    public void hienThi(){
        System.out.printf("Ma nhan vat: %d | Ten nhan vat: %s\n",
                this.maNV, this.tenNV);
        if(!this.vp.isEmpty()){
            this.vp.forEach(v->v.hienThi());
        }
    }
    
    public int demLuotChoi(){
        return this.vp.stream()
            .filter(v -> v instanceof VPTangLuotChoi)
            .mapToInt(v -> ((VPTangLuotChoi) v).getSoLuotTang())
            .sum();
    }
    //2) PT them vp cho nv
    public void anVatPham(VatPham... a){
        this.vp.addAll(Arrays.asList(a));
    }

    /**
     * @return the maNV
     */
    public int getMaNV() {
        return maNV;
    }

    /**
     * @param maNV the maNV to set
     */
    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }

    /**
     * @return the tenNV
     */
    public String getTenNV() {
        return tenNV;
    }

    /**
     * @param tenNV the tenNV to set
     */
    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    /**
     * @return the vp
     */
    public List<VatPham> getVp() {
        return vp;
    }

    /**
     * @param vp the vp to set
     */
    public void setVp(List<VatPham> vp) {
        this.vp = vp;
    }
    
    
}
