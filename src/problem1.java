


class Point {
    int x;
    int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    double distance(Point p) {
        return (Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2)));
    }

}

public class problem1 {
    public static void main(String[] args) {
        Point p1 = new Point(10, 20);
        Point p2 = new Point(4, 5);
        p2.distance(p1);
        //System.out.println(p2.distance(p1));

        Circle c1 = new Circle(p1, 4);
        System.out.println("Area:" + c1.Area());
        System.out.println("Circumference:" + c1.Circumference());
        System.out.println("PointInsideCircle:" + c1.PointInsideCircle(p2));


    }
}
