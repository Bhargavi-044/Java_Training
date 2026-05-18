package Day11;
abstract class Bank
{
	String tid;
	int amount;
	Bank(String tid, int amount)
	{
		this.tid=tid;
		this.amount=amount;
	}
	abstract void display();
}

class Store extends Bank
{
	String sname;
	Store(String tid, int amount, String sname )
	{
		super(tid,amount);
		this.sname=sname;
		
	}
	public void display()
	{
		System.out.println(tid+" "+amount+" "+sname);
	}
}

class refund extends Bank
{
	String reason;
	refund(String tid, int amount, String reason)
	{
		super(tid,amount);
		this.reason=reason;
	}
	public void display()
	{
		System.out.println(tid+" "+amount+" "+reason);
	}
}
public class Abstract3 {
	public static void main(String[]args)
	{
		Store s=new Store("has73eyhwj",700860,"instamart");
		s.display();
		refund r=new refund("has73eyhwj",700860,"wrong product");
		r.display();
		
	}

}
