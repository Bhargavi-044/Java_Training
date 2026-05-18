package Day10;
class parent
{
	public void demo()
	{
		System.out.println("Parent mobile");
	}
}
class child extends parent
{
	public void demo()
	{
		System.out.println("Child mobile");
	}
	
}
public class MethodOverride_polymorphism {
	public static void main(String[]args)
	{
		child obj = new child();
		obj.demo();
	}

}
