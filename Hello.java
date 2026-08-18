import java.util.Scanner;
class calculator{
public double add(double a,double b){
return a+b;
}
public double sub(double a,double b){
return a-b;
}
public double multi(double a,double b){
return a*b;
}
public double divide(double a,double b){
return a/b;
}
public double modul(double a,double b){
return a%b;
}

}
public class Hello{
	public static void main (String [] args){
	Scanner input=new Scanner(System.in);
	calculator obj=new calculator();
	System.out.print("enter a number: ");
	double a= input.nextDouble();
	System.out.println();
	System.out.print("enter the operation(+,-,*,/,%,=): ");
	char s=input.next().charAt(0);
	System.out.print("enter a number: ");
	double b= input.nextDouble();
	switch(s){
	case'+':
		System.out.println("sum of number is: "+obj.add(a,b));
		break;
	case'-':
		System.out.println("diffrence of number is: "+obj.sub(a,b));
		break;
	case'*':
		System.out.println("multiplication of number is: "+obj.multi(a,b));
	case'/':
		System.out.println("division of number is: "+obj.divide(a,b));
		break;
	case'%':
		System.out.println("modulus of number is: "+obj.modul(a,b));
		break;
	default:
		System.out.println("enter a valid operator");
	}
	}
}