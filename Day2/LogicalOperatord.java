package Day2;

import java.util.Scanner;

public class LogicalOperatord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a and b values");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(a>b && b==0);
		System.out.println(a!=b || b>2);
		System.out.println(!(a>b && b==0));

	}

}
