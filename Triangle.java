//class models a Triangle that is also a shape
public class Triangle extends Shape{
    //Data members
    private double side1, side2, side3;
    //Default constructor
    public Triangle(){
        super();
        side1 = side2 = side3 = 1.0;
    }
    /*
     * Constructor with four parameters
     * @param c initial value for color
     * @param s1 initial value for side1
     * @param s2 initial value for side2
     * @param s3 initial value for side3
     */
    public Triangle ( String c,double s1, double s2, double s3){
        super(c);
        side1 = s1;
        side2 = s2;
        side3 = s3;
    }
    /*
     * Accessor for the sides
     * @return value of the sides
     */
    public double getSide1() {return side1;}
    public double getSide2() {return side2;}
    public double getSide3() {return side3;}
    /*
     * Mutator for the sides
     * @param s(n) value for the side(n)
     */
    public void setSide1(double s1){side1=s1;}
    public void setSide2(double s2){side2=s2;}
    public void setSide3(double s3){side3=s3;}
    /*
     * Accessor for the Triangle attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return String.format("%-10s\t%s\t%-10.2f\t%-10.2f\t%-10.2f\t%-10.2f\t%-10.2f",
        "Triangle",super.toString(),side1,side2,side3,getArea(),getPerimeter());
    }
    /*
     * Accessor for the perimeter
     * @return value of the perimeter
     */
    public double getPerimeter(){
        return side1 + side2 + side3;
    }
    /*
     * Accessor for the area
     * @return value of the area
     */
    public double getArea(){
        double p = (side1+side2+side3)/2;
        return Math.sqrt(p*(p-side1)*(p-side2)*(p-side3));
    }
    /*
     * Mutator for the sides
     * @param factor value for the sides to be multiplied by
     */
    public void scale(double factor){
        side1*=factor;
        side2*=factor;
        side3*=factor;
    }
    /*
     * Accessor for a new object with the same attributes as the original
     * @return Object
     */
    public Object clone(){
        return new Triangle(getColor(),side1,side2,side3);
    }
}
