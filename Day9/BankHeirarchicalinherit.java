package Day9;
class Bank
{
	String IFSC;
	Bank(String IFSC)
	{
		this.IFSC=IFSC;
	}
	public void BankDetails()
	{
		System.out.println(IFSC);
	}
}
class Person1 extends Bank
{
	String name;
	String adress;
	Person1(String IFSC ,String name, String adress)
	{
		super(IFSC);
		this.name=name;
		this.adress=adress;
	}
	public void Person1_Details()
	{
		System.out.println(IFSC+" "+name+" "+adress);
	}
	
}
class Person2 extends Bank
{
	String name;
	long Acc_no;
	Person2(String IFSC ,String name,long Acc_no)
	{
		super(IFSC);
		this.name=name;
		this.Acc_no=Acc_no;
	}
	public void Person2_Details()
	{
		System.out.println(IFSC+" "+name+" "+Acc_no);
	}
}
public class BankHeirarchicalinherit {
	public static void main(String[]args)
	{
		Person1 p1=new Person1("SBIN001880","Bhargavi","Doddballapur");
		p1.BankDetails();
		p1.Person1_Details();
		System.out.println();
		Person2 p2=new Person2("SBIN001880","Rakesh",133427997);
		p2.BankDetails();
		p2.Person2_Details();
		
	}
}
