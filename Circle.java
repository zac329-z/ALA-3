//class models a Circle that is also a shape
public class Circle extends Shape{
    //Data member
    private double radius;
    
    //Default constructor
    public Circle(){
        super();
    }
    /*
     * Constructor with two parameters
     * @param c initial value for color
     * @param r initial value for radius
     */
    public Circle(String c, double r){
        super(c);
        radius = r;
    }
    /*
     * Accessor for the radius
     * @return value of the radius
     */
    public double getRadius(){
        return radius;
    }
    /*
     * Mutator for the radius
     * @param r value for the radius
     */
    public void setRadius(double r){
        radius = r;
    }
    /*
     * Accessor for the Circle attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return String.format("%-10s\t%s\t%-10.2f","Circle",super.toString(),radius);
    }
    /*
     * Accessor for the area
     * @return value of the area
     */
    public double getArea(){
        return Math.PI*Math.pow(radius,2);
    }
    /*
     * Accessor for the perimeter
     * @return value of the perimeter
     */
    public double getPerimeter(){
        return 2*Math.PI*radius;
    }
    /*
     * Accessor for a new object with the same attributes as the original
     * @return Object
     */
    public Object clone(){
        return new Circle(super.getColor(),radius);
    }
    /*
     * Mutator for the radius
     * @param factor value for the radius to be multiplied by
     */
    public void scale(double factor){
        radius*=factor;
    }
}
