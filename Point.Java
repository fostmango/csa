**
 * Point class
 * @author Lori Reubenstein
 * described a coordinate point
 */
public class Point {

        private double xCoord;
        private double yCoord;

        /**
         * default constructor
         */
        public Point()		// default constructor
        {
            xCoord = 0.0;
            yCoord = 0.0;
        }
        /**
         * Constructor
         * @param x  type double
         * @param y  type double
         */
        public Point(double x, double y)
        {
            xCoord = x;
            yCoord = y;
        }
        /**
         * getX
         * @return the X coordinate
         */
        public double getX()
        {
            return xCoord;
        }
        /**
         * getY
         * @return the Y coord
         */
        public double getY()
        {
            return yCoord;
        }
        /**
         * toString
         */
        public String toString()	// called when you print a point
        {
            String s = "(" + xCoord + ", " + yCoord + ")";
            return s;
        }



}