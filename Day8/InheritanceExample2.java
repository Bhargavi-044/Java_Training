package Day8;
class Dog1
{
	String name;
	String color;
	Dog1(String name , String color)
	{
		this.name=name;
		this.color=color;
	
	}
	public void DogDetails()
	{
		System.out.println(name+" "+color);
	}
}
class BabyDog extends Dog1
{
	String name;
	String color;
	String breed;
	int age;
	BabyDog(String name, String color, String breed, int age)
	{
		super(name,color);
		this.breed=breed;
		this.age=age;
	}
	public void BabyDogDetails()
	{
		System.out.println(breed+" "+age);
	}
	
}
public class InheritanceExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog1 dog = new Dog1("Charli","white");
		BabyDog puppy = new BabyDog("Rockey","black","Lab",8);
		dog.DogDetails();
		puppy.BabyDogDetails();
		puppy.DogDetails();

	}

}
