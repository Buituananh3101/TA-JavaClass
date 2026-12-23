package B2;

import java.util.ArrayList;
import java.util.List;

public class MatPhang extends DuongThang {

    private double c;

    public MatPhang() {
        super();
        this.c = 0;
    }

    public MatPhang(double a, double b, double c) {
        super(a,b);
        this.c = c;
    }

    public double getC() {
    return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    @Override
    public String toString() {
        return "MatPhang [c=" + c + "]";
    }

    public double tinhKhoangCachDenO() {
        return Math.abs(c)/Math.sqrt(getA()*getA()+getB()*getB()+1);
    }

    public boolean kiemTraDiem(double x, double y, double z) {
        return z==getA()*x+getB()*y+c;
    }


    public static void main(String[] args) {
        List<DuongThang> ds = new ArrayList<>();

        ds.add(new DuongThang(1, -2)); 
        ds.add(new DuongThang(2, 3));
        ds.add(new MatPhang(1, 2, -2)); 
        ds.add(new MatPhang(0, 0, 5));

        // diem a
        double xa = 2.0;
        double ya = 0.0;
        double za = 0.0;
        int dem = 0;

        double tongKhoangCach = 0;

        for (DuongThang dt : ds) {
            tongKhoangCach += dt.tinhKhoangCachDenO();

            if (dt instanceof MatPhang) {
                if (((MatPhang) dt).kiemTraDiem(xa, ya, za)) dem++;
            } else {
                if (dt.kiemTraDiem(xa, ya)) dem++;
            }
        }

        System.out.println(dem);
        System.out.println(tongKhoangCach);
    }
}
