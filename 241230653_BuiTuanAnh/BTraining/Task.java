public class Task {
    private int id;
    private String ten;
    private int tgBD; // Lưu bằng số phút (tính từ 00:00)
    private int tgKT; // Lưu bằng số phút (tính từ 00:00)

    public Task(int id, String ten, int tgBD, int tgKT) {
        this.id = id;
        this.ten = ten;
        this.tgBD = tgBD;
        this.tgKT = tgKT;
    }

    public int getId() {
        return id;
    }

    public String getTen() {
        return ten;
    }

    public int getTgBD() {
        return tgBD;
    }

    public int getTgKT() {
        return tgKT;
    }

    private String phutSangGio(int phut) {
        int h = phut / 60;
        int m = phut % 60;
        return h+":"+m;
    }

    @Override
    public String toString() {
        return "Task [id=" + id + ", ten=" + ten + ", tgBD=" + tgBD + ", tgKT=" + tgKT + "]";
    }


    
}