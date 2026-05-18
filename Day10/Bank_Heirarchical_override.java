package Day10;
class IcicLoan
{
	public double intrest()
	{
		return 9.5;
	}
}
class VehicleLoan extends IcicLoan
{
	public double intrest()
	{
		return 7.5;
	}
}
class EducationLoan extends IcicLoan
{
	public double interst()
	{
		return 4.5;
	}
}
class PersonalLoan extends IcicLoan
{
	public double intrest()
	{
		return 12.5;
	}
}


public class Bank_Heirarchical_override {
	public static void main(String[]args)
	{
		IcicLoan i=new IcicLoan();
		System.out.println("Intrest in Icici bank is "+i.intrest());
		
		VehicleLoan v= new VehicleLoan();
		System.out.println("Intrest for vehicle loan is "+v.intrest());
		
		EducationLoan e =new EducationLoan();
		System.out.println("Intrest for education loan is "+e.interst());
		
		PersonalLoan p = new PersonalLoan();
		System.out.println("Intrest for personal loan is "+p.intrest());
	}

}
