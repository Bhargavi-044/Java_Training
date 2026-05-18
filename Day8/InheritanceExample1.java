package Day8;
//single Inheritance
class A
{
	public void java()
	{
		System.out.println("Java Developers");
	}
}
class B extends A
{
	public void react()
	{
		System.out.println("react developers");
	}
}

public class InheritanceExample1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a=new A();
		//only access class A methods
		a.java();
		B b=new B();
		//access Class A and Class B methods
		b.react();
		//b.java();
	}

}
