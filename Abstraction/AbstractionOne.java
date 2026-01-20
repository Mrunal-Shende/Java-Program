//abstraction

abstract class shapes
{
    abstract void draw();
}
class circle extends shapes
{
    void draw()
    {
    System.out.println("drawing a circle");
    }
}
class rectangleee extends shapes
{
    void draw()
    {
    System.out.println("drawing a rectangle");
    }
}
class AbstractionOne
{
    public static void main(String[]args)
    {
        shapes ref1=new circle();
        shapes ref2= new rectangleee();
        ref1.draw();
        ref2.draw();
    }
}