/**
 * Line class - describes a line segment with 2 endpoints
 * @author Lori Reubenstein
 */
public class Line {
    private Point end1;
    private Point end2;

    /**
     * Constructor
     * @param x1   x coord of point 1
     * @param y1   y coord of point 1
     * @param x2   x coord of point 2
     * @param y2   y coord of point 2
     */
    public Line(double x1, double y1, double x2, double y2)
    {
        end1 = new Point(x1,y1);
        end2 = new Point(x2, y2);
    }
    /**
     * default constructor
     */
    public Line()		
    {
        end1 = new Point();
        end2 = new Point();
    }

    /**
     * distance finds the length of the segment
     * @return double
     */
    public double distance()
    {
        return Math.sqrt(Math.pow(end2.getX()-end1.getX(), 2) + Math.pow(end2.getY()-end1.getY(), 2));
    }
    /**
     * midpoint calculates the midpoint
     * @return Point
     */
   public Point midpoint()
   {
         double midX = (end1.getX() + end2.getX())/2;
         double midY = (end1.getY() + end2.getY())/2;
         Point mid = new Point(midX, midY);
         return mid;
   }

/**
 * slope returns the slope of the line
 * @return double
 */
    public double slope()
    {
        double m = (end2.getY()-end1.getY())/(end2.getX()-end1.getX());
        return m;
    }

    /**
     * toString
     */
    public String toString()
    {
        String s = "Line with endpoints " + end1 + " and " + end2;
        return s;
    }

    /**
     * parallel - returns true if the lines
     * has the same slope as the Line passed in
     * @param otherLine  Line
     * @return boolean
     */
    public boolean parallel(Line otherLine)
    {
        double m1 = this.slope();
        double m2 = otherLine.slope();

        //return m1 == m2;
        return Math.abs(m1-m2) <= .0001;

    }
    /**
     * sameLength - returns true if the lines is
     * the same length as the line passed in
     * @param otherLine Line
     * @return boolean
     */
    public boolean sameLength(Line otherLine)
    {
        double d1 = this.distance();
        double d2 = otherLine.distance();
        return Math.abs(d1-d2) <= .0001;
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Line l1 = new Line(-1,-3, 2,1);
        double dist = l1.distance();
        //Point p1 = l1.midpoint();
        double m = l1.slope();
        System.out.println(l1);
        System.out.println("distance = " + dist);
        //System.out.println("Midpoint = " + p1);
        System.out.println("Slope = " + m);

        Line l2 = new Line(0,0,3,4);
        System.out.println("Slope = " + l2.slope());
        System.out.println("distance = " + l2.distance());
        System.out.println("Parallel? " + l1.parallel(l2));
        System.out.println("Same length? " + l1.sameLength(l2));



    }

}
