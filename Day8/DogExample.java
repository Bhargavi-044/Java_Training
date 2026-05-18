package Day8;
class Dog
{
	String name;
	String color;
	String breed;
	int age;

Dog(String name , String color , String breed , int age)
{
	this.name=name;
	this.color=color;
	this.breed=breed;
	this.age=age;
}
public void DogDetails()
{
	System.out.println(name+" "+color+" "+breed+" "+age);
}
}
public class DogExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog dog = new Dog("Rockey","white","BullDog",5);
		dog.DogDetails();

	}

}
