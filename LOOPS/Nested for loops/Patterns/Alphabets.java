public class Alphabets{
	public static void main(String[] args){
	/*
	A
	BB
	CCC
	DDDD
	*/
	int n=4;
	for(int i=0;i<n;i++){
	char ch=(char)('A'+i);
	for(int j=0;j<=i;j++){
	System.out.print(ch);
	}

	System.out.println();
	
	}
	
	System.out.println("-----------------");
	/*
	A
	AB
	ABC
	ABCD
	*/
	
	
	for(int i=0;i<n;i++){
	for(int j=0;j<=i;j++){
		char ch=(char)('A'+j);
	System.out.print(ch);
	}

	System.out.println();
	
	}
		System.out.println("-----------------");

	/*
	ABCD
	ABC
	AB
	A
	*/
	for(int i=0;i<n;i++){
	for(int j=0;j<=n-i;j++){
		char ch=(char)('A'+j);
	System.out.print(ch);
	}

	System.out.println();
	
	}
	
		System.out.println("-----------------");
	/*
	DDDD
	CCC
	BB
	A
	*/
	
	for(int i=n;i>0;i--){
		char ch=(char)('A'+(i-1));
	for(int j=1;j<=i;j++){
	System.out.print(ch);
	}
	System.out.println();
	
	}
		System.out.println("-----------------");

	
	/*
	E
	DE
	CDE
	BCDE
	ABCDE
	*/
	int m=5;
		for(int i=0;i<m;i++){
			char ch=(char)('A'+m-i-1);
		for(int j=0;j<=i;j++){
		System.out.print(ch++);
		
		}
		System.out.println();
		}
		
			System.out.println("-----------------");

	/*
	   A
	  AB
	 ABC
	ABCD
	*/	
	for(int i=1;i<=n;i++){
		
		for(int j=1;j<=n-i;j++){
			System.out.print(" ");
		}
		for(int j=1;j<=i;j++){
					char ch =(char)('A'+(j-1));

		System.out.print(ch);
		}
		System.out.println();
	}
	
		System.out.println("-----------------");
	
	/*
	   A
	  ABA
	 ABCBA
	ABCDCBA
	
	*/
	for(int i=1;i<=n;i++){
		for(int j=1;j<=n-i;j++){
			System.out.print(" ");
		}
		for(int k=1;k<=i;k++){
			char ch=(char)('A'+(k-1));
			System.out.print(ch);
			}
			for(int l=i-1;l>0;l--){
				char ch=(char)('A'+l-1);
				System.out.print(ch);
				}
				System.out.println();
				
	}
			
			System.out.println("-----------------");

	
	
	}
}