package Day7;
import java.util.Scanner;
class Car1
{
	public void Nexon(String color, String RegNo)
	{
		System.out.println(color);
		System.out.println(RegNo);
	}
	public void Creta(String color , String FuelType)
	{
		System.out.println(color);
		System.out.println(FuelType);
	}
	}

public class CarDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nexon car color");
		String color=sc.nextLine();
		System.out.println("Enter RegNo of Nexon car");
		String RegNo=sc.nextLine();
		Car1 car = new Car1();
		System.out.println("Nexon details");
		System.out.println();
		car.Nexon(color, RegNo);
		System.out.println(" Enter color of creta car");
		String color1=sc.nextLine();
		System.out.println("Enter Fuel Type of creta car");
		String FuelType=sc.nextLine();
		
		System.out.println("creta details");
		System.out.println();
		car.Creta(color1,FuelType);

	}

}
