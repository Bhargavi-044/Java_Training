package Day9;
class Car
{
	String color;
	int price;
	Car(String color,int price)
	{
		this.color=color;
		this.price=price;
	}

public void carDetails()
{
	System.out.println(color+" "+price);
}
}
class BMW extends Car
{
	
	BMW(String color,int price)
	{
		super(color,price);
	}
	public void BMW_details()
	{
		System.out.println(color+" "+price);
	}
}
class AUDI extends Car
{
	AUDI(String color,int price)
	{
		super(color,price);
	}
	public void AUDI_details()
	{
		System.out.println(color+" "+price);
	}
}

public class CAR_heirarchical {
	public static void main(String[]args)
	{
		BMW car1=new BMW("white", 100000);
		car1.BMW_details();
		System.out.println();
		AUDI car2=new AUDI("Black",1763000);
		car2.AUDI_details();
	}

}
