package Day7;
class Mobile
{
	int battery = 100;
	public void MobileDetails(String name , String color , String RAM , String ROM)
	{
		System.out.println(name+" "+color+" "+RAM+" "+ROM);
	}
	public void message()
	{
		if(battery<20)
		{
			System.out.println("Low battery please charge");
		}
		else if(battery >=21 && battery <=60)
		{
			System.out.println("u used most of ur bettery");
		}
		else
		{
			System.out.println("u have enough battery to use");
		}
	}
}

public class MobileExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile mobile = new Mobile();
		mobile.MobileDetails("Redmi9", "indigo","8GB","64GB");
		mobile.message();
	}

}
