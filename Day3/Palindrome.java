package Day3;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int n1=n;
		int m=0;
		int rev=0;
		while(n!=0) {
			m=n%10;
			rev=rev*10+m;
			n=n/10;
		}
		System.out.println("when reversed "+rev);
		if(n1==rev) {
			System.out.println("number is palindrome");
		}
		else {
			System.out.println("number is not a palindrome");
		
		

	}


	}

}
