package Day10;
class MethodOVERLOADING
{
	public int Area(int s)
	{
		return s*s;
	}
	public int Area(int l, int b)
	{
		return l*b;
	}
	public double Area(double r)
	{
		return 2.142*(r*r);
	}
}
public class AreaMethodOverloading {
	public static void main(String[]args)
	{
		MethodOVERLOADING area= new MethodOVERLOADING();
		System.out.println("Area of square: "+area.Area(10));
		System.out.println("Area of rectangle: "+area.Area(10,50));
		System.out.println("Area of circle: "+area.Area(2.1));
				
	}

}
