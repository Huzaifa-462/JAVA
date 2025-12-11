public class Perfectnumber{
	public static void main(String[] args){
	int n=5,sum=0;
	// perfect number
	
	for(int i=1;i<=n/2;i++){
		int rem=n%i;
		sum=sum+rem;
	}
		if(sum==n){
		System.out.println(n+ " "+"perfect no.");
		}
		else{
		System.out.println(n+" "+"not a perfect no.");
		}
	
	}



}