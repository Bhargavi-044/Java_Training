package Day14;
import java.util.Scanner;

public class EvenOddcount {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int n=sc.nextInt();
		System.out.println("Enter array elements");
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
			 arr[i]=sc.nextInt();
		}
		int even=0,odd=0;
		for(int i=0;i<n;i++)
		{
			if(arr[i]%2==0)
			{
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("Count of even numbers is "+even);
		System.out.println("Counr of odd numbers is "+odd);
		
	}

}
