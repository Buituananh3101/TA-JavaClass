package v07_TryCatchFinally;

import java.util.ArrayList;
import java.util.Scanner;

public class Equal {
    private int mNv;
    private String tenNv;
    private Double hsLuong;

    public Equal(int mNv, String tenNv, Double hsLuong) {
        this.mNv = mNv;
        this.tenNv = tenNv;
        this.hsLuong = hsLuong;
    }

    public boolean equal(Equal a){
        if(a.hsLuong==this.hsLuong) return true;
        else return false;
    }

    @Override
    public boolean equals(Object o){
        Equal e = (Equal)o;
        return true ? e.tenNv.equals(this.tenNv) : false; // Nhớ phần pool
    }
    
    public static void main(String[] args) {

        // Làm quen

        // Equal a = new Equal(1, "a", 3.5);
        // Equal b = new Equal(2, "a", 4.0);
        // System.out.println(a.equal(b));
        // System.out.println(a.equals(b));

        // Bài tập

        // xây dựng 1 list nhân viên, kiểm tra một nhân viên từ bàn phím
        // có trong list ko

        ArrayList<Equal> a = new ArrayList<>();

        a.add(new Equal(1, "A", 3.5));
        a.add(new Equal(2, "B", 4.0));
        a.add(new Equal(3, "C", 2.8));
        a.add(new Equal(4, "D", 5.2));

        Scanner sc = new Scanner(System.in);

        // Hàm contain dựa trên equals
        Equal o = new Equal(Integer.parseInt(sc.nextLine()), sc.nextLine(), Double.parseDouble(sc.nextLine()));
        if (a.contains(o)) System.out.println("Co");
        else System.out.println("Ko");

        
    }
}
