public class Armstrongnumber{
	public static void main(String[] args){
	int a=152,sum=0;
	int m=a;
	while(a>0){
	int n=a%10;
	a=a/10;
	sum=sum+n*n*n;
	}
	if (sum==m){
		System.out.println(sum);
	System.out.println("Armstrong number");
	}
	else{
		System.out.println("Not Armstrong number");
	}
	}
}
