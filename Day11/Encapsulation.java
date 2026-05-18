package Day11;
class A7
{
	private String name="ajay";
	private int age=18;
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the age
	 */
	public int getAge() {
		return age;
	}
	/**
	 * @param age the age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}
	
	
}

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A7 obj=new A7();
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		obj.setName("ruchi");
		obj.setAge(17);
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		}

}
