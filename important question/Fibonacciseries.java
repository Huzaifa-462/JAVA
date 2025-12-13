public class Fibonacciseries{
	public static void main(String[] args){
	int a=0,b=1;
	int n=5;
	
	System.out.print(a);
	System.out.print(" "+ b);
	for(int i=2;i<n;i++){
		
	System.out.print( " "+(a+b));
	a=b;
	b=a+b;
	}
	}
}