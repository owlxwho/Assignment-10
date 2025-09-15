
package Baitap10925;

import java.util.*;
public class SinhVien extends Nguoi{
    Scanner kb = new Scanner(System.in);
    
    private String maSinhVien;
    private String renLuyen;

    public SinhVien(){}
    public SinhVien(String hoVaTen, String maSinhVien, String gioiTinh, Date ngaySinh, int cccd) {
        super(hoVaTen, gioiTinh, ngaySinh, cccd);
        this.maSinhVien = maSinhVien;
    }

    public String getRenLuyen() {
        return renLuyen;
    }

    public void setRenLuyen(String renLuyen) {
        this.renLuyen = renLuyen;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(String maSinhVien) {
        this.maSinhVien = maSinhVien;
    }
    
    @Override
    public void nhap(){
        super.nhap();
        System.out.print("- Nhap ma sinh vien: ");
        setMaSinhVien(kb.nextLine());
        System.out.println("- Nhap danh gia ren luyen: ");
        danhGiaRenLuyen();
    }
    
    @Override
    public void in(){
        super.in();
        System.out.println("-> Ma sinh vien: " + getMaSinhVien());
        System.out.print("\n-> Danh gia ren luyen: ");
        danhGiaRenLuyen();
    }
    
    @Override
    public void traTienDoXe() {
        System.out.println("-> Sinh vien: 2000d/luot");
    }
    
    @Override
    public void capNhatNguoiBangCccd(int cccd){
        super.capNhatNguoiBangCccd(cccd);
        System.out.print("- Nhap ma sinh vien: ");
        setMaSinhVien(kb.nextLine());
        System.out.println("- Nhap danh gia ren luyen: ");
        danhGiaRenLuyen();
    }
    
    public void danhGiaRenLuyen() {
        System.out.println("-> Danh gia ren luyen: 1-Gioi, 2-Kha, 3-Trung binh, 4-Yeu: ");
        int tl = kb.nextInt();
        if (tl == 1) {
            setRenLuyen("Gioi");
        } else if (tl == 2) {
            setRenLuyen("Kha");
        } else if (tl == 3) {
            setRenLuyen("Trung binh");
        } else if (tl == 4) {
            setRenLuyen("Yeu");
        } else {
            setRenLuyen("Khong hop le");
        }
    }
}
