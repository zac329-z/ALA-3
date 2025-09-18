
//abstract class models a Shape that is comparable, cloneable, and scalable
public abstract class Shape implements Comparable<Shape>, Cloneable, Scalable{
    //data member
    private String color;
    //protected constructor for an abstract class
    protected Shape(){
        color = "none";
    }
    /*protected constructor for an abstract class with one parameter
     * @param color initial value for the color
     */
    protected Shape(String color){
        this.color=color;
    }
    /*
     * Accessor for the color
     * @return value of the color
     */
    public String getColor() {return color;}
    /*
     * Mutator for the color
     * @param color value for the color
     */
    public void setColor(String color) {this.color=color;}

     /*
     * Accessor for the Shape attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return String.format("%-10", color);
    }
    //abstract classes to model subclasses
    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract Object clone();
    public abstract void scale(double factor);
    /*
     * Accessor to compare Shape objects
     * @return int that is positive, negative, or 0 based on the comparison
     */
    public int compareTo(Shape s){
        Double area1 = this.getArea();
        Double area2 = s.getArea();
        return area1.compareTo(area2);
    }
    
}
