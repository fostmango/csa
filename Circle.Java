public class Circle {
    private double radius;

    public Circle(double r){
        this.radius = r;
    }

    public Circle(){
        this.radius = 1.0;
    }

    public double getRadius(){
        return radius;
    }

    public double getArea(){
        return Math.PI * radius * radius;
    }

    public double getCircumference(){
        return 2 * Math.PI * radius;
    }

    public String toString(){
        return String.valueOf(radius);
    }
}
