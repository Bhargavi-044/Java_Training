package Day10;
class abc
{
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
	public void add(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
}
public class MethodOverloading_Polymorphism {
	public static void main(String[]args)
	{
		abc obj=new abc();
		obj.add(3, 8);
		obj.add(52, 70, 2);
	}

}
