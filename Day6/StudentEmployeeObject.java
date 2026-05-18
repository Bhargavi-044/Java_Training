package Day6;

class Student{
	String S_name="Bhargavi G";
	String S_branch="Information Science";
	String S_USN ="1SJ22IS015";
	long phone = 720493341;
}
class Employee{
	String E_name="Vandana";
    String E_role="Developer";
    int E_salary = 100000;
}

public class StudentEmployeeObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student st=new Student();
		Employee em=new Employee();
		System.out.println("Student Details: ");
		System.out.println(st.S_name);
		System.out.println(st.S_branch);
		System.out.println(st.S_USN);
		System.out.println(st.phone);
		System.out.println();
		System.out.println("Employee Details: ");
		System.out.println(em.E_name);
		System.out.println(em.E_role);
		System.out.println(em.E_salary);
		

	}

}
