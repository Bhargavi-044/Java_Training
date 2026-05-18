package Day12;
interface A
{
	void demo();// by default considered as abstract methods
	void java();
}
class B implements A
{
	public void demo()
	{
		System.out.println("Hello demo");
	}
	public void java()
	{
		System.out.println("Hello Java");
	}
}
public class InterfaceExample1 {
	public static void main(String[]args)
	{
		A obj=new B();
		obj.demo();
		obj.java();
	}

}
