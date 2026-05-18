package Day20;
interface i
{
	static void demo()
	{
		System.out.println("Demo");
	}
	default void java()
	{
		System.out.println("java");
	}
}
class j implements i
{
	
}
public class Static_default_java8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		j obj=new j();
		obj.java();
		i.demo();

	}

}
