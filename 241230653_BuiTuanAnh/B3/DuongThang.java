package v05_TruuTuong_;

public class DuongThang {
    private double a;
    private double b;

    public DuongThang() {
        this.a = 0;
        this.b = 0;
    }

    public DuongThang(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }



    @Override
    public String toString() {
        return "DuongThang [a=" + a + ", b=" + b + "]";
    }

    // b) 
    public double tinhKhoangCachDenO() {
        return Math.abs(b) / Math.sqrt(a * a + 1);
    }

    public boolean kiemTraDiem(double x, double y) {
        return y == a * x + b;
    }

    public double tinhKhoangCachDenDiem(double x, double y) {
        return Math.abs(a * x - y + b) / Math.sqrt(a * a + 1);
    }

    public double kCDen(Point p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'kCDen'");
    }
    
}