
package Baitap10925;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
public abstract class Nguoi {
    Scanner kb = new Scanner(System.in);
    
    public String hoVaTen;
    public String gioiTinh;
    public Date ngaySinh;
    public int cccd;
    
    public Nguoi(){}
    public Nguoi(String hoVaTen, String gioiTinh, Date ngaySinh, int cccd) {
        this.hoVaTen = hoVaTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.cccd = cccd;
    }

    public String getHoVaTen() {
        return hoVaTen;
    }

    public void setHoVaTen(String hoVaTen) {
        this.hoVaTen = hoVaTen;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public int getCccd() {
        return cccd;
    }

    public void setCccd(int cccd) {
        this.cccd = cccd;
    }
    
    public void nhap(){
        System.out.println("- Nhap thong tin: ");
        System.out.print("- Nhap ho va ten: ");
        setHoVaTen(kb.nextLine());
        System.out.print("- Nhap ngay sinh: ");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String ngaySinhString = kb.nextLine();
        try{
            setNgaySinh(sdf.parse(ngaySinhString));
        }catch(ParseException ex){
            System.out.println("Loi: " + ex.getMessage());
        }
        System.out.print("- Nhap gioi tinh: ");
        setGioiTinh(kb.nextLine());
        System.out.print("- Nhap CCCD: ");
        //setCccd(Integer.parseInt(kb.nextLine()));
        setCccd(kb.nextInt());
    }
    
    public void capNhatNguoiBangCccd(int cccd){
        System.out.println("- Nhap thong tin: ");
        System.out.print("- Nhap ho va ten: ");
        setHoVaTen(kb.nextLine());
        System.out.print("- Nhap ngay sinh: ");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String ngaySinhString = kb.nextLine();
        try{
            setNgaySinh(sdf.parse(ngaySinhString));
        }catch(ParseException ex){
            System.out.println("Loi: " + ex.getMessage());
        }
        System.out.print("- Nhap gioi tinh: ");
        setGioiTinh(kb.next());
        System.out.print("- Nhap CCCD: ");
        setCccd(cccd);
    }
    
    public void in(){
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("-> Ho va ten: " + getHoVaTen());
        System.out.println("-> Ngay sinh: " + sdf.format(getNgaySinh()));
        System.out.println("-> Gioi tinh: " + getGioiTinh());
        System.out.println("-> CCCD: " + getCccd());
    }
    
    public abstract void traTienDoXe();
}
