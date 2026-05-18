package Day14;

import java.util.Scanner;

public class DuplicateNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter array size");
			int n=sc.nextInt();
			System.out.println("Enter array elements");
			int arr[]=new int[n];
			for(int i=0;i<n;i++)
			{
				 arr[i]=sc.nextInt();
			}
			System.out.println("repeated elements are:");
			for(int i=0;i<n;i++)
			{
				for(int j=i+1;j<n;j++)
				{
				if(arr[i]==arr[j])
				{
					System.out.println(arr[i]);
				}
			}
			}

	}

}
