package B2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // c
        List<DuongThang> ds = new ArrayList<>();
        ds.add(new DuongThang(1, 2));  
        ds.add(new DuongThang(-1, 0)); 
        ds.add(new DuongThang(2, -4));  
        ds.add(new DuongThang(0, 5));   

        for (DuongThang dt : ds) {
            System.out.println(dt.toString());
        }

        // Diem a
        double xa = 2.0;
        double ya = 0.0;
        int dem = 0;
        
        for (DuongThang dt : ds) {
            if (dt.kiemTraDiem(xa, ya)) {
                System.out.println(dt.toString());
                dem++;
            }
        }
        System.out.println(dem);

        double tongKhoangCach = 0;
        for (DuongThang dt : ds) {
            tongKhoangCach += dt.tinhKhoangCachDenO();
        }
        
        System.out.println( tongKhoangCach);
    }
}