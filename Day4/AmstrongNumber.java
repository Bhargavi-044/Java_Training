package Day4;
import java.util.Scanner;

public class AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a  3 digit number");
		int num=sc.nextInt();
		int n=num;
		while(num>0) {
			int d= num%10;
			sum=sum+(d*d*d);
			num=num/10;
		}
		System.out.println(sum);
		if(sum==n) {
			System.out.println("number is amstrong");
		}
		else {
			System.out.println("number is not amstrong");
		}
	}

}
