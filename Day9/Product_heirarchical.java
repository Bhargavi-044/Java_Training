package Day9;
class Product
{
	String name;
	int price;
	Product(String name , int price)
	{
		this.name=name;
		this.price=price;
	}
	public void Product_Details()
	{
		System.out.println(name+" "+price);
	}
	
}
class Electronics extends Product
{
	Electronics(String name, int price)
	{
		super(name,price);
	}
	public void Electronics()
	{
		
		System.out.println(name);
		System.out.println("after discount of 10% = "+price*0.1);
	}
}
class Grocery extends Product
{
	Grocery(String name,int price)
	{
		super(name,price);
	}
	public void GroceryDetails()
	{
		
		System.out.println(name);
		System.out.println("after discount of 5%: = "+price*0.05);
		
	}
	
}

class Fashion extends Product
{
    Fashion(String name,int price)
	{
		super(name,price);
	}
	public void fashionDetails()
	{
		
		System.out.println(name);
		System.out.println("after discount of 20% ="+price*0.2);
		
	}
	
}
public class Product_heirarchical {
	public static void main(String[]args)
	{
		Electronics E1=new Electronics("Refrigerator",100000);
		E1.Electronics();
		System.out.println();
		Grocery G1 = new Grocery("Tomato",1000);
		G1.GroceryDetails();
		System.out.println();
		Fashion F1=new Fashion("Kurthi",600);
		F1.fashionDetails();
	}

}
