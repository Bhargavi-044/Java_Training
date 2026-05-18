package Day9;
class A
{
	public void demo1()
	{
		System.out.println("Grand parent");
	}
}
class B extends A
{
	public void demo2()
	{
		System.out.println("both parent and child");
	}
}
class C extends B
{
	public void demo3()
	{
		System.out.println("child ");
	}
}

public class MultiLevelInherit1 {
	public static void main(String[]args) {
		C obj=new C();
		obj.demo1();
		obj.demo2();
		obj.demo3();
		
	}
}
