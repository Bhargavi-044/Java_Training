package Day6;

 class Person{
	 String name="Bhargavi";
	 int age=22;
	
}
 class dog{
	 String name="Rockey";
	 String color="white";
	 int age=2;
 }
public class OOP1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person obj = new Person();
		System.out.println(obj.name +" "+ obj.age);
		dog obj1=new dog();
		System.out.println(obj1.name +" "+ obj1.color +" "+obj1.age);
	}

}
