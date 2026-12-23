package v05_TruuTuong_;

public class Line implements iShape{
    private double weight;
    public Point a,b;
    public Line() {
    }
    public Line(double weight, Point a, Point b) {
        this.weight = weight;
        this.a = a;
        this.b = b;
    }
    @Override
    public String toString() {
        return String.format("duongThang [weight=%.2f, a=%s, b=%s]", weight, a.toString(), b.toString());
    }
    @Override
    public double area() {
        return 0;
    }
    @Override
    public double perimeter() {
        return weight;
    }
    @Override
    public void moveSelf(double dx, double dy) {
        a.moveSelf(dx, dy);
        b.moveSelf(dx, dy);
    }
    @Override
    public iShape moveNew(double dx, double dy) {
        return new Line(weight,a.moveNew(dx, dy),b.moveNew(dx, dy));
    }
    
    @Override
    public iShape zoom(double ratio) {
        return new Line(weight * ratio, (Point)a.zoom(ratio), (Point)b.zoom(ratio));
    }

    @Override
    public double kCDen(Point p) {
       DuongThang d = new DuongThang(a.x - b.x, a.y - b.y);
       return d.kCDen(p);
    }
    @Override
    public Point getTam() {
        return new Point((a.x + b.x) / 2, (a.y + b.y) / 2);
    }
    @Override
    public iShape zoomDuaVaoTam(Point p, double t) {
        double ax = p.x + (a.x - p.x) * t;
        double ay = p.y + (a.y - p.y) * t;
        double bx = p.x + (b.x - p.x) * t;
        double by = p.y + (b.y - p.y) * t;
        return new Line(weight * t, new Point(ax, ay), new Point(bx, by));
    }
    @Override
    public iShape xoay(Point p, double t) {
        double rad = Math.toRadians(t);
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        Point ax = new Point(p.x + (a.x - p.x) * cos - (a.y - p.y) * sin, p.x + (a.x - p.x) * sin + (a.y - p.y) * cos);
        Point bx = new Point(p.x + (b.x - p.x) * cos - (b.y - p.y) * sin, p.x + (b.x - p.x) * sin + (b.y - p.y) * cos);
        
        return new Line(weight, ax, bx);
    }
}
