public class Divisor{
	public static void main(String[] args){
	int n=15;
	System.out.println("Divisor of number "+n +" are:");
	for(int i=1;i<=n/2;i++){
	if(n%i==0){
	System.out.println(i);
	}
	
	}
	System.out.println(n);
	}
}