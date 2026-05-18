package Day7;
import java.util.Scanner;
		class Bank
		{
			int balance = 1000;
			public void deposit(int amount)
			{
				balance = balance+amount;
				System.out.println("Deposited Amount: "+amount);
				System.out.println("Balance availabe is: "+balance);
			}
			public void withdraw(int amount)
			{
				if(amount<=balance)
				{
				balance = balance-amount;
				System.out.println("Amount withdrawn successfully");
				System.out.println("Balance amount is : "+balance);
			}
				else
				{
					System.out.println("Insufficient balance");
				}
		}
		}

		public class BankExample {

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				Scanner sc= new Scanner(System.in);
				Bank bank = new Bank();
				System.out.println("Enter amount to deposite");
				int amount = sc.nextInt();
				bank.deposit(amount);
				System.out.println("Enter amount to withdraw");
				int amount1=sc.nextInt();
				bank.withdraw(amount1);
				

			}

		}


	


