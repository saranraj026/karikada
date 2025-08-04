import java.util.Scanner;
interface Shape
{
double getArea();
} 
class Rectangle implements Shape
{
doube length;
double beadth;
Rectan
{
length = 1;
breadth = b;
}
public double getArea()
{
return length * breadth;
}
}
class circle implents Shape
{
double radius;
Circle(double r)
{
radius = r;
}
public double getArea()
{
return 22.0/7.0*radius*radius;
}
}
class Triangle implents Shape
{
double base;
double height;
Triangle(doubleb,doubleh)
{
base = b;
height = h;
}
public double getArea()
{
return 0.5 * base * height;
}
}
class Ex9
{
public static void main(string args[])
{
Scanner scan=new Scanner (System.in);
System.out.println("Enter length and Breadth of Rectangle:");
double le=scan.nextInt();
double br=scan.nextInt();
Shape rectangle = New Rectangle(le,br);
System.out.println("Enter Radius of circle:");
double rad=scan.nextInt();
Shape circle= new Circle(rad);
System.out.print.ln("Enter Base and Height of Triangle:");
double ba=scan.nextInt();
double ht=scan.nextInt();
Shape trainagle = new Traingle(ba,ht);
System.out.println("Area of the rectangle:"+ rectangle.getArea());
System.out.println("Area of the circle:"+circle.getArea());
System.out.println("Area of the triangle:"+triangle.getArea());
}
}
