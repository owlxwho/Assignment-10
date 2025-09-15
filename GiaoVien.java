
package Baitap10925;

import java.util.*;
public class GiaoVien extends Nguoi{
    Scanner kb = new Scanner(System.in);
    
    private String maGiaoVien;
    private String xepLoaiThiDua;
    
    public GiaoVien(){}
    public GiaoVien(String maGiaoVien, String xepLoaiThiDua, String hoVaTen, String gioiTinh, Date ngaySinh, int cccd) {
        super(hoVaTen, gioiTinh, ngaySinh, cccd);
        this.maGiaoVien = maGiaoVien;
        this.xepLoaiThiDua = xepLoaiThiDua;
    }

    public String getMaGiaoVien() {
        return maGiaoVien;
    }

    public void setMaGiaoVien(String maGiaoVien) {
        this.maGiaoVien = maGiaoVien;
    }

    public String getXepLoaiThiDua() {
        return xepLoaiThiDua;
    }

    public void setXepLoaiThiDua(String xepLoaiThiDua) {
        this.xepLoaiThiDua = xepLoaiThiDua;
    }

    @Override
    public void traTienDoXe() {
        System.out.println("-> Giao vien: Mien phi");
    }
    
    @Override
    public void nhap(){
        super.nhap();
        System.out.print("- Nhap ma giao vien: ");
        setMaGiaoVien(kb.nextLine());
        System.out.println("- Nhap xep loai thi dua: ");
        xepLoaiThiDua();
    }
    
    @Override
    public void in(){
        super.in();
        System.out.println("-> Ma giao vien: " + getMaGiaoVien());
        System.out.print("\n-> Xep loai thi dua: ");
        xepLoaiThiDua();
    }
    
    public void xepLoaiThiDua() {
        System.out.println("-> Xep loai thi dua: 1-A, 2-B, 3-C: ");
        int tl = kb.nextInt();
        if (tl == 1) {
            setXepLoaiThiDua("A");
        } else if (tl == 2) {
            setXepLoaiThiDua("B");
        } else if (tl == 3) {
            setXepLoaiThiDua("C");
        }else {
            setXepLoaiThiDua("Khong hop le");
        }
    }
    
}
