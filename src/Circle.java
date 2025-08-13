
public class Circle {
    Point center;
    double radius;

    Circle(Point center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    double Area() {
        return Math.PI * Math.pow(radius, 2);
    }

    double Circumference() {
        return 2*Math.PI*radius;
    }

    public boolean PointInsideCircle(Point x){
        if (center.distance(x)<radius){
            return true;
        }
        return false;
    }

}




