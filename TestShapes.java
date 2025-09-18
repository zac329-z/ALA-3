
public class TestShapes {
    //main code
    public static void main(String[] args){
       
        //Create Shape array
        Shape[] shapes = new Shape[8];
        //Add shapes to array
        shapes[0] = new Circle("black",2.5);
        shapes[1] = new Triangle("green",6.0,6.0,6.0);
        shapes[2] = new Rectangle("red",5.0,3.0);
        shapes[3] = new Pentagon("yellow",7.0);
        //Clone existing shapes and add to array
        shapes[4] = (Shape)shapes[0].clone(); //downcasting from Object to Shape
        shapes[5] = (Shape)shapes[1].clone();
        shapes[6] = (Shape)shapes[2].clone();
        shapes[7] = (Shape)shapes[3].clone();
        //modify cloned shapes
        shapes[4].scale(2.0);
        shapes[5].setColor("Orange");
        ((Rectangle)shapes[6]).setLength(10.0); //downcasting from Shape to Rectangle
        ((Pentagon)shapes[7]).setSide(4.0);
        //print list of shapes
        for(Shape s:shapes){
            System.out.println(s);
        }
        //sort array of shapes
        java.util.Arrays.sort(shapes);
        //print list of shapes
        for(Shape s:shapes){
            System.out.println(s);
        }
    }
}
