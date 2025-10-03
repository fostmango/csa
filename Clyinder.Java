public class Clyinder{

    private Circle base;
    private double height;
    
public Cylinder(double r, double h){
    base = new Circle(r);
    height = h;
}
public double vol(){
    return base.getArea*height;
}
public double sa(){
    return base.getCircumference*height+base.getArea*2
}

}