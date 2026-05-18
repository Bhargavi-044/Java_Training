package Day13;

public class Array_sum_avg {
	public static void main(String[]args)
	{
		int arr[]= {8,3,2,4,5,9};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		int avg=sum/arr.length;
		System.out.println("sum is: "+sum);
		System.out.println("avg is: "+avg);
	}

}
