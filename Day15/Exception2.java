package Day15;

public class Exception2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5};
		try {
		System.out.println(arr[8]);
	}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println(e);
		}
		catch(Exception e)
		{
			System.out.println("Array size is fixed");
		}
		finally {
			System.out.println("Hi");
		}
}
}