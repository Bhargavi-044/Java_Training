package Day16;
class zomato extends Thread
{
	public void run()// inside thread only method we can use is run()
	{
		for(int i=0;i<3;i++)
		{
		System.out.println("Order confirmed from zomato");
		}
	}
}
class swiggy extends Thread
{
	public void run()
	{
		for(int i=0;i<4;i++)
		{
		System.out.println("Order confirmed from swiggy");
		}
	}
}
public class ThreadExample1 {
	public static void main(String[]args)
	{
		zomato obj1=new zomato();
		swiggy obj2=new swiggy();
		obj1.start();//run() is accessed when start() method is called
		obj2.start();
	}

}
