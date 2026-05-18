package Day3;
import java.util.Scanner;


public class ReverseOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int m=0;
		int rev=0;
		while(n!=0) {
			m=n%10;
			rev=rev*10+m;
			n=n/10;
		}
		System.out.println("when reversed "+rev);
		

	}

}
