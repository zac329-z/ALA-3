//class models a Pentagon that is also a shape
public class Pentagon extends Shape{
    //Data member
    private double side;

    //Default constructor
    public Pentagon(){
        super();
        side = 1.0;
    }
     /*
     * Constructor with two parameters
     * @param c initial value for color
     * @ param s initial value for side
     */   
    public Pentagon(String c, double s){
        super(c);
        side = s;
    }
    /*
     * Accessor for the side
     * @return value of the side
     */    
    public double getSide(){return side;}
    /*
     * Mutator for the side
     * @param r value for the side
     */
    public void setSide(double r){side = r;}
    /*
     * Accessor for the Pentagon attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return String.format("%-10s\t%s\t%-10.2f\t%-10.2f\t%-10.2f",
        "Pentagon",super.toString(),side,getArea(),getPerimeter());
    }
     /*
     * Accessor for the area
     * @return value of the area
     */   
    public double getArea(){
        return 0.25*Math.sqrt(5+2*Math.sqrt(5))*Math.pow(side,2);
    }
    /*
     * Accessor for the perimeter
     * @return value of the perimeter
     */
    public double getPerimeter(){
        return 5*side;
    }
    /*
     * Accessor for a new object with the same attributes as the original
     * @return Object
     */
    public Object clone(){
        return new Pentagon(getColor(), side);
    }
    /*
     * Mutator for the side
     * @param factor value for the side to be multiplied by
     */
    public void scale(double factor){
        side*=factor;
    }
}
