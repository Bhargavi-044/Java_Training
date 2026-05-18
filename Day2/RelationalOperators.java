package Day2;

import java.util.Scanner;

public class RelationalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a and b values");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("Greater:"+(a>b));
		System.out.println("Lesser:"+(a<b));
		System.out.println("Greater than or equal to:"+(a>=b));
		System.out.println("Less than or equal to:"+(a<=b));
		System.out.println("Equal to:"+(a==b));
		System.out.println("Not equal to:"+(a!=b));


	}

}
