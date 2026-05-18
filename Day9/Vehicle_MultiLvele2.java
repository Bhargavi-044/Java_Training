package Day9;
class Vehicle
{
	String Number_of_Wheels;
	String Fuel_type;
	Vehicle(String Number_of_Wheels , String Fuel_type)
	{
		this.Number_of_Wheels=Number_of_Wheels;
		this.Fuel_type=Fuel_type;
	}
	public void VehicleDetails()
	{
		System.out.println(Number_of_Wheels+" "+Fuel_type);
	}
}
class Bike extends Vehicle
{
	String color;
	String Regis_No;
    Bike(String color , String Regis_No,String Fuel_type,String Number_of_Wheels)
	{
    	super(Fuel_type,Number_of_Wheels);
		this.color=color;
		this.Regis_No=Regis_No;
		
	}
public void BikeDetails()
{
	System.out.println(color +" "+Regis_No+" "+Fuel_type+" "+Number_of_Wheels);
}
	
}
class Rider extends Bike
{
	
	int Price;
	Rider(String color , String Regis_No,String Fuel_type,String Number_of_Wheels , int Price)
	{
		super(color,Regis_No,Fuel_type,Number_of_Wheels);
	}
	public void RiderDetails()
	{
		System.out.println(color +" "+Regis_No+" "+Fuel_type+" "+Number_of_Wheels+" "+Price);
	}

}



public class Vehicle_MultiLvele2 {
	public static void main(String[]args)
	{
		Rider obj = new Rider("Red","KA0176B14","Petrol","2W",10000);
		obj.VehicleDetails();
		obj.BikeDetails();
		obj.RiderDetails();
		
	}

}
