package Day4;
import java.util.Scanner;

public class FactorialUsingFOR {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int factorial=1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		if(n==0) {
			System.out.println("Factorial of 0 is "+factorial);
		}
		
		else {
			
		
		for(int i=1;i<=n;i++) {
			factorial*=i;
		
		
		}
		System.out.println("Factorial of "+n+" is "+factorial);
		}
	}

}
