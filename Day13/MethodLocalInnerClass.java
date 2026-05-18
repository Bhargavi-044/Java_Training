package Day13;
class a
{
	void demo()
	{
		class b
		{
			void demo1()
			{
				System.out.println("Method local inner class");
			}
		}
		b obj= new b();
		obj.demo1();
	}
}

public class MethodLocalInnerClass {
	public static void main(String[]args)
	{
		a obj1=new a();
		obj1.demo();
	}

}
