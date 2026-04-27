class Point{
    int x,y;
    Point(int x, int y){
        this.x=x;
        this.y=y;
    }
    void display_point(){
        System.out.println("Center:("+x+","+y+")");
    }
}

class Circle{
    double radius;
    Point p;
    Circle(double r, int x, int y){
        radius=r;
        p=new Point(x,y);
    }
    double calc_area(){
        return 3.14*radius*radius;
    }
    void display(){
        System.out.println("Radius: "+radius);
        p.display_point();;
        System.out.println("Area of circle: "+calc_area());
    }
}

public class PointCircle{
    public static void main(String[] args) {
        Circle c=new Circle(7.0,3,4);
        c.display();
    }
}