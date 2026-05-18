package Day1;
import java.util.Scanner;

public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name of the student");
		String name=sc.nextLine();
	
		System.out.println("Enter USN number of the student");
		String USN=sc.nextLine();
		System.out.println("Enter Department of the student");
		String branch=sc.nextLine();
		
		System.out.println("Enter age of the student");
		int age=sc.nextInt();
		System.out.println(name+" "+age+" "+USN+" "+branch);
	}

}
