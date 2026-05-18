package Day16;
class zomato1 implements Runnable
{
	public void run()// inside thread only method we can use is run()
	{
		for(int i=0;i<3;i++)
		{
		System.out.println("Order confirmed from zomato");
		}
	}
}
class swiggy1 implements Runnable
{
	public void run()
	{
		for(int i=0;i<4;i++)
		{
		System.out.println("Order confirmed from swiggy");
		}
	}
}

	
public class RunnableExample1 {
	public static void main(String[]args)
	{
		zomato1 obj1=new zomato1();
		swiggy1 obj2=new swiggy1();
		Thread t1=new Thread(obj1);//we cannot create object for interface(Runnable) , so taking help of classes(Thread)
		Thread t2= new Thread(obj2);
		t1.start();
		//run() is accessed when start() method is called
		try
		{
			Thread.sleep(4000);
		}
		catch(Exception e)
		{
			System.out.println(e);
			
		}
		t2.start();
	
}

}


