package Day2;
import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter year");
		int year=sc.nextInt();
		if(year%4==0 && year%100!=0 || year%400==0) {
			//checking for every 4 years, 100 years and 400 years
			System.out.println("year "+year+" is a leap year");
		
		}
		else {
			System.out.println("year "+year+" is not a leap year");
		}
	}

}
