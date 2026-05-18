package Day9;
interface fruits
{
	default void apple(String color, int price)
	{
		System.out.println(color+" "+price);
	}
	static void mango(String name, int price)
	{
		System.out.println(name+" "+price);
	}
	
	
}
class A2 implements fruits
{
	
}
public class FruitsExample {
	public static void main(String[]args)
	{
		A2 obj=new A2();
		obj.apple("Red",80);
		fruits.mango("Ripe",100);
	}

}
