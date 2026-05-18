package Day12;
interface A1
{
	default void person(String name, int age)
	{
		System.out.println(name+" "+age);
	}
	static void dog(String color)
	{
		System.out.println(color);
	}
}
class B1 implements A1
{
	
}
public class InterfaceExample2 {
	public static void main(String[]args)
	{
		B1 obj=new B1();
		obj.person("Bhargavi", 22);
		A1.dog("White");
	}

}
