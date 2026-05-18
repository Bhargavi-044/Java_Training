package Day11;
abstract class a
{
	abstract void java();
	abstract void display();
	void demo()
	{
		System.out.println("hello");
	}
	
}
class b extends a
{
	public void java()
	{
		System.out.println("Hi");
	}
	public void display()
	{
		System.out.println("react");
	}
}
public class Abstarct1 {
	public static void main(String[] args)
	{
		b obj=new b();
		obj.demo();
		obj.display();
		obj.java();
		
	}

}
