public class nestedIf{
	public static void main(String[] args)
	{
	int a= 9;
	if((a&1)==0){
	
			if(a>=10){
		System.out.println("Number is even and greater than ten");
	
			}
			else
			{
		System.out.println("number is even but not greater than ten");
			}
		
	}
	else{
		if(a>10)
		{
		System.out.println("number is odd and greater than ten");
		}
		
			else{
		System.out.println("Number is odd and not greater than ten ");
			}
	}
	
	
	}
	
}
