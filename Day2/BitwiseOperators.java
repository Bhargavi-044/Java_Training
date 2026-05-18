package Day2;

import java.util.Scanner;

public class BitwiseOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a and b values");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(a&b);
		System.out.println(a|b);
		System.out.println(a^b);
		System.out.println(~b);
		System.out.println(a<<2);
		System.out.println(b>>1);
		
	}

}
