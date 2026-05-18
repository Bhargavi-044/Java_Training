package Day4;
import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		if(num==0) {
			System.out.println("enter the number which doesn't start with 0");
			
		}
		else {
			while(num!=0) {
				num=num/10;
				count++;
				
			}
			System.out.println(count);
		}
	}

}
