package v05_TruuTuong_;

public interface iShape {

    public double area();
    public double perimeter();

    public void moveSelf(double dx, double dy); // tự tịnh tiến
    public iShape moveNew(double dx, double dy); // đưa điểm mới
    
    public iShape zoom(double ratio); 

    public double kCDen(Point p);

    public Point getTam();

    public iShape zoomDuaVaoTam(Point p, double r);

    public iShape xoay(Point p, double r);
}