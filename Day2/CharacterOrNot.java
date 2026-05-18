package Day2;

public class CharacterOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='7';
		if(ch>='a' && ch<='z') {
			System.out.println("lowercase alphabets");
		}
		else if(ch>='A' && ch<='Z') {
			System.out.println("uppercase alphabets");
		}
		else if(ch>='0' && ch<='9') {
			System.out.println("numbers");
		}
		else {
			System.out.println("special characters");
		}

	}

}
