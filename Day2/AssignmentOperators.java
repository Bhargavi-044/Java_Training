package Day2;
import java.util.Scanner;

public class AssignmentOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of a");
		int a= sc.nextInt();
		//System.out.println(a=1);
		System.out.println(a+=1);
		System.out.println(a-=1);
		System.out.println(a*=1);
		System.out.println(a/=1);
		System.out.println(a%=1);
		System.out.println(a<<=1);
		System.out.println(a>>=1);
		System.out.println(a&=3);
		System.out.println(a^=4);

	}

}
