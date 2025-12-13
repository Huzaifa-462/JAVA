public class Primenumber{
	public static void main(String[] args){
	int n=2;
		boolean isp=true;

	for(int i=2;i<=n/2;i++){
	if(n%i==0){
	isp=false;
	break;
	}
	
	}
	if(isp){
	System.out.println("the number is prime");}
	else{System.out.println("not a prime number");
	}
	
	}
}