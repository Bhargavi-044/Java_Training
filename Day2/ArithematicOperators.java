package Day2;
import java.util.Scanner;

public class ArithematicOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a and b values");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("addition:"+(a+b));
		System.out.println("subtraction:"+(a-b));
		System.out.println("multiplication:"+(a*b));
		System.out.println("division:"+(a/b));
		System.out.println("modulus:"+(a%b));

	}

}
