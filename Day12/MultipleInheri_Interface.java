package Day12;
interface parent1
{
	void parent1demo(String color);
}
interface parent2
{
	void parent2demo(float height);
}
class child1 implements parent1,parent2
{
	public void parent1demo(String color)
	{
		System.out.println(color);
	}
	public void parent2demo(float height)
	{
		System.out.println(height);
	}
}
public class MultipleInheri_Interface {
	public static void main(String[]args){
		child1 c=new child1();
		c.parent1demo("white");
		c.parent2demo(5.2f);
	}

}
