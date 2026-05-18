package Day9;
class A1
{
	public void java()
	{
		System.out.println("Parent class");
	}
}
class B1 extends A1
{
	public void react()
	{
		System.out.println("Child class 1");
	}
}
class C1 extends A1
{
	public void script()
	{
		System.out.println("Child class 2");
	}
}
public class HeirarchicalInherit1 {
	public static void main(String[]args)
	{
		C1 obj = new C1();
		obj.script();
		obj.java();
		System.out.println();
		B1 obj1 = new B1();
		obj1.react();
		obj1.java();
		
	}

}
