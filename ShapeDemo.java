class Shape{
    public void draw(){
        System.out.println("Drawing a shape... ");
    }
    public void erase(){
        System.out.println("Erasing a shape... ");
    }
}
class Circle extends Shape{
    @Override
    public void draw(){
        System.out.println("Drawing a Circle... ");
    }
    @Override
    public void erase(){
        System.out.println("Erasing a Circle...");
    }
}
class Triangle extends Shape{
    @Override
    public void draw(){
        System.out.println("Drawing a Triangle... ");
    }
    @Override
    public void erase(){
        System.out.println("Erasing a Triangle...");
    }
}
class Square extends Shape{
    @Override
    public void draw(){
        System.out.println("Drawing a Square... ");
    }
    @Override
    public void erase(){
        System.out.println("Erasing a Square...");
    }
}
public class ShapeDemo {
    public static void main(String[] args) {
        Shape shape1=new Circle();
        Shape shape2=new Triangle();
        Shape shape3=new Square();
        shape1.draw();
        shape2.erase();
        shape1.draw();
        shape2.erase();
        shape1.draw();
        shape2.erase();

      
        
        

    }
 




}
