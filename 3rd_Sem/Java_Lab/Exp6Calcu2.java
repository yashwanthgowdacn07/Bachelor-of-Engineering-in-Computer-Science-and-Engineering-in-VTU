package OOPS;
import OOPS.Exp6Calcu;

public class Exp6Calcu2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num1=10;
		int num2=5;
		
		int sum=Exp6Calcu.add(num1, num2);
		int diff=Exp6Calcu.sub(num1, num2);
		int prod=Exp6Calcu.mult(num1, num2);
		int quo=Exp6Calcu.div(num1, num2);
		
		System.out.println("Sum: "+sum);
		System.out.println("Difference: "+diff);
		System.out.println("Product: "+prod);
		System.out.println("Quotient: "+quo);
		
	}
}
