package Day5;
import java.util.Scanner;
public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		boolean temp=true;
		System.out.println("Enter a value");
		int n=sc.nextInt();
		if(n<2) {
			temp=false;
			System.out.println(temp);
			System.out.println("not a prime number");
		}
		else {
			for(int i=2;i<=n;i++) {
				if(n%i==0) {
					temp=false;
				}
			}
			if(temp==true) {
				System.out.println("prime number");
			}
			else {
				System.out.println("Not a prime number");
			}
		}
	}

}
