public class Product{
	public static void main(String[] args){
	int n=453,p=1;
	while(n>0){
	int r=n%10;
	p=p*r;
	n=n/10;
	
	}
	System.out.println(p);
	
	}
}