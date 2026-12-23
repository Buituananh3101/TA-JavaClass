import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static int doiSangPhut(String gio) {
        String[] phan = gio.split(":");
        int h = Integer.parseInt(phan[0]);
        int m = Integer.parseInt(phan[1]);
        return h * 60 + m;
    }

    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Task> ds = new ArrayList<>();

        Scanner sc = new Scanner(new File("data.txt"));
        while (sc.hasNextLine()) {
            String dong = sc.nextLine().trim();
            if (dong.isEmpty()) continue;

            String[] mang = dong.split("\\s+");
            if (mang.length >= 4) {
                int id = Integer.parseInt(mang[0].trim());
                String ten = mang[1];
                int tgBD = doiSangPhut(mang[2]);
                int tgKT = doiSangPhut(mang[3]);

                ds.add(new Task(id, ten, tgBD, tgKT));
            }
        }
        sc.close();

        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i).toString());
        }


        for (int i = 0; i < ds.size() - 1; i++) {
            for (int j = i + 1; j < ds.size(); j++) {
                if (ds.get(i).getTgBD() > ds.get(j).getTgBD()) {
                    Task tam = ds.get(i);
                    ds.set(i, ds.get(j));
                    ds.set(j, tam);
                }
            }
        }

        int maxTre = 0;
        int maxKT = ds.get(0).getTgKT();

        for (int i = 1; i < ds.size(); i++) {
            Task hienTai = ds.get(i);

            if (hienTai.getTgBD() > maxKT) {
                int tre = hienTai.getTgBD() - maxKT;
                if (tre > maxTre) {
                    maxTre = tre;
                }
            }
            
            if (hienTai.getTgKT() > maxKT) {
                maxKT = hienTai.getTgKT();
            }
        }

        System.out.println("\n=> Tre lon nhat: " + maxTre + " phut.");
    }
}