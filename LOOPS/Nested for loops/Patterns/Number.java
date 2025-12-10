public class Number{
	public static void main(String[] args){
		int n=4;
	/*
	1 2 3 4 5 
	6 7 8 9 10 
	11 12 13 14 15
	*/
	
	for(int i=1;i<=4;i++){
		for(int j=1;j<=i;j++)
		{
			System.out.print("* ");
			
		}
		System.out.println();
		}
	System.out.println("-----------------");
	
	
	/*
	1
	23
	456
	78910
	*/
	
	for (int i=1;i<=4;i++){
		int a=1;
	for(int j=1;j<=i;j++){
	System.out.print(a++);
	}
	System.out.println();
	}
	System.out.println("-----------------");
	
	/*
	1
	10
	101
	1010
	*/
	
	for(int i=1;i<=n;i++){
		boolean flag=(i&1)!=0;
		for(int j=1;j<=i;j++){
			if(flag){
				System.out.print("1 ");
			}
			else{
			System.out.print("0 ");
			}
			flag=!flag;
		}
		System.out.println();
	}
	System.out.println("-----------------");

/*
1
12
123
1234
*/
for(int i=1;i<=n;i++){
	for(int j=1;j<=i;j++){
		System.out.print(j);
	}
	System.out.println();
	}
	System.out.println("-----------------");

	/*
	1
	22
	333
	4444
	*/
	
	for(int i=1;i<=n;i++){
		for(int j=1;j<=i;j++){
		System.out.print(i);
		}
		System.out.println();
	}
		System.out.println("-----------------");


	/*
	4444
	333
	22
	1
	*/
	
	for(int i=n;i>0;i--){
		for(int j=1;j<=i;j++){
			System.out.print(i);
			
		}
		System.out.println();
	}
		System.out.println("-----------------");


	/*
	1234
	123
	12
	1
	*/
	for(int i=n;i>0;i--){
	for(int j=1;j<=i;j++){
		System.out.print(j);
	}
	System.out.println();
	}
	System.out.println("-----------------");

	/*
	   1
	  12
	 123
	1234
	*/
	
	for(int i=1;i<=n;i++){
		for(int j=1;j<=n-i;j++){
			System.out.print(" ");
		}
		for(int j=1;j<=i;j++){
		System.out.print(j);
		}
		System.out.println();
	}
	
		System.out.println("-----------------");
	/*
	   1
	  121
	 12321
	1234321
	
	*/
	for(int i=1;i<=n;i++){
	for (int j=1;j<=n-i;j++){
	System.out.print(" ");
	}
	for(int k=1;k<=i;k++){
	System.out.print(k);
	}
	for(int l=i-1;l>0;l--){
	System.out.print(l);
	}
	System.out.println();
	}		
		System.out.println("-----------------");






	}

}