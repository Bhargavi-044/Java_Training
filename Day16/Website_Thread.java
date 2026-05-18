package Day16;
class zepto extends Thread
{
	String id;
	String pname;
	int price;
	zepto(String id, String pname, int price)
	{
		this.id=id;
		this.pname=pname;
		this.price=price;
	}
	public void run()
	{
		System.out.println("Order is confirmed with order id "+id);
		try {
			Thread.sleep(2000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("shipping the product");
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.err.println("Product details");
		System.out.println("Product name: "+ pname );
		System.out.println("Price: "+price);
	}
}
class instamart extends Thread
{
	String id;
	String pname;
	int quantity;
	instamart(String id, String pname,int quantity)
	{
		this.id=id;
		this.pname=pname;
		this.quantity=quantity;
	}
	public void run()
	{
		System.out.println("Order confirmed with order id "+id);
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("shipping done");
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("Order is on the way");
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.err.println("Product details");
		System.out.println("Product name: "+pname);
		System.out.println("quantity: "+quantity);
	}
	
}
class bigbasket extends Thread
{
	String id;
	String pname;
	String color;
	int price;
	bigbasket(String id, String pname,String color,int price)
	{
		this.id=id;
		this.pname=pname;
		this.color=color;
		this.price=price;
	}
	public void run()
	{
		System.out.println("order confirmed with order id "+id);
		try
		{
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("Shipping done");
		try
		{
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("Order is on the way");
		try
		{
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.err.println("Product details:");
		System.out.println("Product name: "+pname);
		System.out.println("color: "+color);
		System.out.println("Price: "+price);
	}
}
class game extends Thread
{
	String id;
	String u_name;
	game(String id,String u_name )
	{
		this.id=id;
		this.u_name=u_name;
	}
	public void run()
	{
		System.out.println("Car race");
		try
		{
			Thread.sleep(2000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("loading..");
		try
		{
			Thread.sleep(1000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("1....2....3....");
		try
		{
			Thread.sleep(1000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		System.out.println("Start");
	}
	public void run1()
	{
		System.err.println("user profile");
		System.out.println("Id: "+id);
		System.out.println("Name: "+u_name);
	}
}
public class Website_Thread {
	public static void main(String[]args)
	{
		zepto z=new zepto("A1234D13","kurthi",2000);
		z.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		instamart i=new instamart("S123ru4","chocolate",3);
		i.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		zepto z1=new zepto("A1234D13","kurthi",2000);
		z1.start();
		bigbasket b=new bigbasket("Q1jhdsg28","Pant","Red",1000);
		b.start();
		try
		{
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		game g=new game("123shmcn","ABC");
		g.start();
		g.run1();
	}

}
