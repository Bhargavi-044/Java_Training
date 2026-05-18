package Day13;
abstract class AA
{
	abstract void demo();
}

public class AnonymusInnerClass {
	public static void main(String[]args)
	{
		AA obj=new AA()
				{
			public void demo()
			{
				System.out.println("anonymus class");
			}
				};
				obj.demo();
	}

}
