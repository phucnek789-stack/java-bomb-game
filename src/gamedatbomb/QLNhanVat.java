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
public class QLNhanVat {
    private List<NhanVat> ds = new ArrayList<>();

    //1) PT them nhan vat vao ds
    public void themNV(NhanVat... a){
        this.ds.addAll(Arrays.asList(a));
    }
    
    //3) PT hien thi thong tin nv va thong tin cac vp nv dang co
    public void hienThi(){
        this.ds.forEach(n->n.hienThi());
    }
    
    //4) PT xac dinh tong so luot choi cua nv theo ma nv
    public int demSoLuotChoi(int id){
        NhanVat nv = this.ds.stream().filter(n->n.getMaNV()==id).findFirst().get();
        if(nv!=null)
            return nv.demLuotChoi();
        return 0;
    }
    
    //5) Sap xep giam dan cac nv theo so luong vp
    public void sapXep(){
        this.ds.sort((NhanVat h1, NhanVat h2) -> h2.getVp().size() - h1.getVp().size());
    }
    
    /**
     * @return the ds
     */
    public List<NhanVat> getDs() {
        return ds;
    }

    /**
     * @param ds the ds to set
     */
    public void setDs(List<NhanVat> ds) {
        this.ds = ds;
    }
}
