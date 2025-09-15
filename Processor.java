
package Baitap10925;

import java.util.*;
public class Processor {
    public static void main(String[] args) {
        DanhSachNguoi danhSachNguoi = new DanhSachNguoi();
        Scanner kb = new Scanner(System.in);
        int luaChonTiepTuc;
        
        do{
            System.out.println("\nMenu: ");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("1. Nhap thong tin (Sinh Vien / Giao Vien)");
            System.out.println("2. Xuat danh sach");
            System.out.print("- Chon chuc nang: ");
            luaChonTiepTuc = Integer.parseInt(kb.nextLine());
            switch(luaChonTiepTuc){
                case 1:
                    System.out.println("\nThem moi mot nguoi vao danh sach");
                    System.out.println("Nhap ai? 1-Sinh vien, 2-Giao vien");
                    int luaChonChucNang = Integer.parseInt(kb.nextLine());
                    if(luaChonChucNang == 1){
                        SinhVien sv = new SinhVien();
                        danhSachNguoi.themDanhSach(sv);
                    }else if(luaChonChucNang == 2){
                        GiaoVien gv = new GiaoVien();
                        danhSachNguoi.themDanhSach(gv);
                    }else{
                        System.out.println("Nhap sai");
                    }
                    break;
                case 2:
                    System.out.println("\n-Danh sach tat ca moi nguoi: ");
                    danhSachNguoi.xuatDanhSach();
                    break;
                case 3:
                    break;
                default: 
                    System.out.println("Lua chon khong hop le, vui long chon lai: ");
                    break;
            }
            System.out.println("Tiep tuc khong? 1-co, 0-khong");
            luaChonTiepTuc = Integer.parseInt(kb.nextLine());
        }while(luaChonTiepTuc != 0);
    }
}
