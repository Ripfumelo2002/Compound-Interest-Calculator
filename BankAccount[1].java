
import java.util.Scanner;


public class BankAccount

{//Compound interest Calculator

	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	
	     double principal;
	     double rate;
	     int timeCompounded;
	     int years;
	     double amount;
	     
	     System.out.print("Enter the principal amount: ");
	     principal =sc.nextDouble();
	     
	     System.out.print("Enter the interest rate (in %) : ");
	     rate= sc.nextDouble()/100;
	     
	     System.out.print("Enter the # of times compounded per year: ");
	     timeCompounded =sc.nextInt();
	     
	     System.out.print("Enter the # of years: ");
	     years = sc.nextInt();
	     
	     amount = principal * Math.pow(1 + rate / timeCompounded, timeCompounded * years);
	     
	     
	     System.out.println("The amount after "+ years+ " is: $"+amount);
	     sc.close();
	}
}
