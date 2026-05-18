package Day8;
class abc1
{
	String name;
	int age;

abc1(String name , int age)
{
	this.name=name;
	this.age=age;
}
public void java()
{
	System.out.println(name+" "+age);
}
}
public class ConstructorExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abc1 obj = new abc1("Bhargavi ", 22);
		obj.java();

	}

}

