package Day13;

class outer1
{
	private class inner 
	{
		public void demo()
		{
			System.out.println("Inner class");
		}
	}
	public void fullStack()
	{
		inner i=new inner();
		i.demo();
	}
}


public class InnerclassExample2 {

	public static void main(String[]args)
	{
		outer1 o=new outer1();
		o.fullStack();
	}

}


