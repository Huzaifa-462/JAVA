public class Replace{
	public static void main(String[] args){
	int a=5,b=3;
	// 1) by using third variable
	int c=a;
	a=b;
	b=c;
	System.out.println("a is: "+a +"  "+ "b is: " +b);
	
	
	
	
	//2)  without using third variable
	
	int d=5,e=3;
	d=d+e;
	e=d-e;
	d=d-e;
	System.out.println("d is: "+d +"  "+ "e is: " +e);
	
	
	
	
	// 3) by using exor operator
	int m=5,n=3;
	m=m+n;
	n=m-n;
	m=m-n;
	
	
	System.out.println("m is"+m+ "  "+ "n is "+n);
	
	
	}

}