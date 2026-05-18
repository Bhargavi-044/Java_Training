package Day5;

import java.util.Scanner;

public class PatternReverseRightAngleTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of columns");
		int n=sc.nextInt();
		for(int i=n;i>=1;i--) {
			
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
