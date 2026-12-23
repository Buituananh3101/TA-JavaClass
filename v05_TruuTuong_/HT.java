package v05_TruuTuong_;

public class HT implements iShape {
    private Point i;
    private Double r;

    
    public HT(Point i, Double r) {
        this.i = i;
        this.r = r;
    }
    
    public HT() {
    }
    

    @Override
    public String toString() {
        return String.format("hinhTron [i=%s, r=%.2f]", i.toString(), r);
    }

    @Override
    public double area() {
        return Math.PI*r*r;
    }
    @Override
    public double perimeter() {
        return 2*Math.PI*r;
    }
    @Override
    public void moveSelf(double dx, double dy) {
        i.moveSelf(dx, dy);
    }
    @Override
    public iShape moveNew(double dx, double dy) {
        return new HT(i.moveNew(dx, dy), r);
    }
    
    @Override
    public iShape zoom(double ratio) {
        return new HT((Point) i.zoom(ratio), r * ratio);
    }
    @Override
    public double kCDen(Point p) {
        return this.i.dis(p);
    }

    @Override
    public Point getTam() {
        return this.i;
    }

    @Override
    public iShape zoomDuaVaoTam(Point p, double t) {
        return new HT(this.i, r * t);
    }

    @Override
    public iShape xoay(Point p, double t) {
        return new HT(this.i, r * t);
    }
}
