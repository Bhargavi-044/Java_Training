package Day12;
interface c1
{
	void c1details(String C_name, String Adress);
}
interface c2 extends c1
{
	 void c2details(String E_name, int salary , String role); 
	
}
interface c3 extends c1
{
	 void c3details(String dept_name , String project);
	
}
class Details implements c1,c2,c3
{
	public void c1details(String C_name, String Adress) {
	
	
		System.out.println(C_name+" "+Adress);
	}
	public void c2details(String E_name, int salary , String role) 
	{
		System.out.println(E_name+" "+salary);
	}
	public void c3details(String dept_name , String project)
	{
		System.out.println(dept_name+" "+project);
	}


	
}
public class InterfaceExample4 {
	public static void main(String[]args)
	{
		Details d=new Details();
		d.c1details("Tata STRIVE","Hebbal");
		d.c2details("Bhargavi", 100009,"Developer");
		d.c3details("IT","Java Full stack development");
		
		
	}

}
