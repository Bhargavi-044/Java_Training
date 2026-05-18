package Day7;
import java.util.Scanner;
class Operations
{
	public void add(int a , int b) 
	{
		System.out.println("Addition= "+(a+b));
		
	}
	public int sub(int a,int b)
	{
		return a-b;
	}
	public void multi(int a,int b)
	{
		System.out.println("Multiplication= "+(a*b));
	}
	public int division(int a, int b)
	{
		return a/b;
	}
	
}

public class AddSubMultiDivision {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any two values");
		int n=sc.nextInt();
		int m=sc.nextInt();
		Operations operation = new Operations();
		operation.add(n,m);
		System.out.println("Subtraction= "+operation.sub(n, m));
		operation.multi(n, m);
		System.out.println("division= "+operation.division(n,m));

	}

}
