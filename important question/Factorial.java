public class Factorial{
public static void main(String[] args){
	// by using for loop
	int a=4,res=1;
	for(int i=1;i<=a;i++){
	res=res*i;
	}
	System.out.println("Factorial of "+a+" is "+res);
// by using while loop
int ans=1;
int m=1;
   while(m<=a)
   {
   ans=ans*m;
   m++;
   }
   System.out.println("factorial of "+a+" is "+ans);
}
}