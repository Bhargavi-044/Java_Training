package Day13;
class outer
{
	class inner // can create object using outer class only when class is public
	{
		public void demo()
		{
			System.out.println("Inner class");
		}
	}
}
public class InnerClassExample1 {
	public static void main(String[]args)
	{
		outer o=new outer();
		outer.inner i=o.new inner();
		//outer_class_name.inner_class_name inner_object_name = outer_object_name inner_class_name
		i.demo();
	}

}
