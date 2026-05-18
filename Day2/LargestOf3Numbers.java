package Day2;
import java.util.Scanner;
public class LargestOf3Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a,b,c");
		int a=sc.nextInt();
		int b= sc.nextInt();
		int c=sc.nextInt();
		if(a>b && a>c) {
			System.out.println(a+" is largest");
		}
		else if(b>a && b>c) {
			System.out.println(b+" is largest");
		}
		else
		{
			System.out.println(c+" is largest");
		}

	}

}
