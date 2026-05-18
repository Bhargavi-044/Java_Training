package Day4;
import java.util.Scanner;


public class ExampleDOWHILE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value");
		int n=sc.nextInt();
		do {
			System.out.println(i);
			i++;
		}while(i<=n);

	}

}
