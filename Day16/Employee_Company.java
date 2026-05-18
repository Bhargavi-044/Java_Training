package Day16;
class Employee extends Thread
{
	String id;
	String name;
	String role;
	String C_name;
	String D_name;
	Employee(String id, String name, String role, String C_name, String D_name)
	{
		this.id=id;
		this.name=name;
		this.role=role;
		this.C_name=C_name;
		this.D_name=D_name; 
		
	}
	public void run()
	{
		System.err.println("Employee Details: ");
		System.out.println("id: "+id);
		System.out.println("name: "+name);
		System.out.println("role: "+role);
		System.out.println("Company name: "+C_name);
		System.out.println("Department name: "+D_name);
	}
}
class company extends Thread
{
	String name;
	String branch;
	String address;
	company(String name, String branch, String address)
	{
		this.name=name;
		this.branch=branch;
		this.address=address;
	}
	public void run()
	{
		System.err.println("Company details");
		System.out.println("Company name: "+name);
		System.out.println("Branch: " +branch);
		System.out.println("Address: "+address);
	}
}
public class Employee_Company {
	public static void main(String[]args)
	{
		Employee E=new Employee("S1sdjhy","Bhargavi","Developer","Htech","IT");
		E.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		Employee e1=new Employee("sadgy2334","Chandu","Tester","Itech","IT");
		e1.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		Employee e2=new Employee("6asgfq3","Gaana","Developer","Lgtech","IT");
		e2.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		company C=new company("Htech","It","Hebbal");
		C.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		company C1=new company("Gtech","It","Banglore");
		C1.start();
		try {
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		company C2=new company("Indotech","It","Doddballapur");
		C2.start();
	}

}
