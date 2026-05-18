package Day11;
abstract class Abc
{
	abstract void message(String m);
	void success()
	{
		System.out.println("data updated");
	}
}
class bda extends Abc
{
	public void message(String m)
	{
		System.out.println(m+" message sent");
	}
}
public class Abstract2 {
	public static void main(String[]args)
	{
		bda obj=new bda();
		obj.message("Hello");
		obj.success();
			
				}
	}


