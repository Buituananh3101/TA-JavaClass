package v05_TruuTuong_;
// thi giữa kì có phần này interface
public class HCN implements iShape {
    private double cd,cr;
    private Point tam;

    public HCN() {
    }
    public HCN(double cd, double cr, Point tam) {
        this.cd = cd;
        this.cr = cr;
        this.tam = tam;
    }
    
    @Override
    public String toString() {
        return String.format("hinhChuNhat [cd=%.2f, cr=%.2f, tam=%s]", cd, cr, tam.toString());
    }
    @Override
    public double area() {
        return cd*cr;
    }
    @Override
    public double perimeter() {
        return (cd+cr)*2;
    }
    @Override
    public void moveSelf(double dx, double dy) {
        tam.moveSelf(dx, dy);
    }
    @Override
    public iShape moveNew(double dx, double dy) {
        return new HCN(cd, cr,tam.moveNew(dx, dy));
    }
    
    @Override
    public iShape zoom(double ratio) {
        return new HCN(cd * ratio, cr * ratio, (Point) tam.zoom(ratio));
    }

    public double dis(HCN s){
        return this.tam.dis(s.tam);
    }
    @Override
    public double kCDen(Point p) {
        return this.tam.dis(p);
    }
    @Override
    public Point getTam() {
        return this.tam;
    }

    @Override
    public iShape zoomDuaVaoTam(Point p, double r) {
        return new HCN(cd * r, cr * r, this.tam);
    }

    @Override
    public iShape xoay(Point p, double r) {
        return new HCN(cd, cr, this.tam);
    }
}
