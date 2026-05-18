package Day12;
interface parent
{
	void parentdemo(String color);
}
interface child extends parent
{
	void childdemo(float height);
}
class grandchild implements child
{
	public void parentdemo(String color)
	{
		System.out.println(color);
	}
	public void childdemo(float height)
	{
		System.out.println(height);
	}
}

public class InterfaceExample3 {
	public static void main(String[]args)
	{
		grandchild c = new grandchild();
		c.parentdemo("white");
		c.childdemo(5.7f);
	}

}
