//class models a Rectangle that is also a shape
public class Rectangle extends Shape{
    //Data members
    private double length;
    private double width;

    //Default constructor
    public Rectangle(){
        super();
        length = 1.0;
        width = 1.0;
    }
       /*
     * Constructor with three parameters
     * @param c initial value for color
     * @param l initial value for length
     * @param w initial value for width
     */
    public Rectangle(String c, double l, double w){
        super(c);
        length = l;
        width = w;
    }
    /*
     * Accessor for the length
     * @return value of the length
     */
    public double getLength(){
        return length;
    }
    /*
     * Accessor for the width
     * @return value of the width
     */
    public double getWidth(){
        return width;
    }
    /*
     * Mutator for the length
     * @param r value for the lenth
     */
    public void setLength(double l){
        length = l;
    }
    /*
     * Mutator for the width
     * @param r value for the width
     */
    public void setWidth(double w){
        width = w;
    }
    /*
     * Accessor for the Rectangle attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return String.format("%-10s\t%s\t%-10.2f\t-10.2f","Rectangle",super.toString(),length,width);
    }
    /*
     * Accessor for the area
     * @return value of the area
     */
    public double getArea(){
        return length*width;
    }
    /*
     * Accessor for the perimeter
     * @return value of the perimeter
     */
    public double getPerimeter(){
        return (2*length)+(2*width);
    }
    /*
     * Accessor for a new object with the same attributes as the original
     * @return Object
     */
    public Object clone(){
        return new Rectangle(getColor(),length,width);
    }
    /*
     * Mutator for the length and width
     * @param factor value for the length and width to be multiplied by
     */
    public void scale(double factor){
        length*=factor;
        width*=factor;
    }
}
