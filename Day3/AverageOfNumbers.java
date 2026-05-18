package Day3;

import java.util.Scanner;

public class AverageOfNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int i=1;
		int sum=0;
		
		while(i<=n) {
			sum=sum+i;
			i++;
			
		}
		System.out.println("sum = "+sum);
		int avg=sum/n;
		System.out.println("Average ="+avg);
	}


	}


