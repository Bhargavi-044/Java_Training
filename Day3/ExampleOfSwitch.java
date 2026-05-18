package Day3;


public class ExampleOfSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char c ='R';
		switch(c)
		{
			case 'R':
				System.out.println("Stop");
				break;
			case 'G':
				System.out.println("Go");
				break;
			case 'Y':
				System.out.println("Be Ready");
				break;
			default:
				System.out.println("Enter a valid color");
				break;
			
		}

	}

}
