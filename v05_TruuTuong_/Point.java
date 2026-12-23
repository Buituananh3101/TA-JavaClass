package v05_TruuTuong_;

public class Point implements iShape{
    public double x,y;

    public Point() {
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return String.format("Diem [x=%.2f, y=%.2f]", x, y);
    }

    @Override
    public double area() {
        return 0f;
    }

    @Override
    public double perimeter() {
        return 0f;
    }

    @Override
    public void moveSelf(double dx, double dy) {
        this.x=this.x+dx;
        this.y=this.y+dy;
    }

    @Override //chú ý chỗ override này
    public Point moveNew(double dx, double dy) {
        return new Point(this.x+dx,this.y+dy);
    }
    
    @Override
    public iShape zoom(double ratio) {
        return new Point(this.x * ratio, this.y * ratio);
    }

    // @Override // ko phải override, ko để ở interface
    public double dis(Point s) {
        return Math.sqrt(Math.pow(this.x - s.x, 2) + Math.pow(this.y - s.y, 2));
    }

    @Override
    public double kCDen(Point p) {
        return this.dis(p);
    }

    @Override
    public Point getTam() {
        return this;
    }

    @Override
    public iShape zoomDuaVaoTam(Point p, double ratio) {
        return this;
    }

    @Override
    public iShape xoay(Point p, double angle) {
        return this;
    }
}
