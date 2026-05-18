package Day7;
import java.util.Scanner;
class Car{
	int speed = 50;
	public void CarSpeed(int m) 
	{
		speed=speed+m;
		System.out.println("Speed of car now is " +speed+ "km/hr");
		
	}
}

public class CarSpeed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Car car = new Car();
		System.out.println("Initial speed of car is "+car.speed);
		System.out.println("Enter speed of Accelerator");
		int s=sc.nextInt();
		
		car.CarSpeed(s);

	}

}
