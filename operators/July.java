public class July{
	public static void main(String [] args){

pattern p1=new pattern();
//p1.star();

p1.Alphabets();


	}
}
class pattern{
	public void star(){ //question based on star pattern
		/*
		****
		****
		****
		****
		*/
	int n=4,m=4;
	for(int i=0;i<n;i++){
		for(int j=0;j<m;j++){
			System.out.print(" *");
		}
		System.out.println();
	}
System.out.println("...............................");

	/*
	*
	**
	***
	****
	*/

	for(int i=0;i<n;i++){
		for(int k=0;k<=i;k++){
			System.out.print(" *");
			}
System.out.println();
	}
System.out.println("...............................");

/*
****
***
**
*
*/

for(int i=n;i>0;i--){
	for(int j=i;j>0;j--){
		System.out.print(" *");

	}
	System.out.println();
}

System.out.println("...............................");



/*
*
**
***
****
***
**
*

*/

for(int i=0;i<n;i++){
	for (int j=0;j<=i;j++){
		System.out.print(" *");
	}
	System.out.println();
}
	for(int i=n-1;i>0;i--){
		for(int j=i;j>0;j--){
			System.out.print(" *");

		}
		System.out.println();
	}
System.out.println("...............................");

	/*
	   *
	  **
	 *** 
	****


	*/

	for(int i=1;i<=n;i++){
		for (int j=n;j>i;j--){
			System.out.print(" ");
		}
	for(int k=1;k<=i;k++){
		System.out.print("*");

	}
	System.out.println();
	}
System.out.println("...............................");

	/*
	****
	*  *
	*  *
	****
	*/


	for (int i=0;i<n;i++){
		for (int j=0;j<n;j++){
			if (i==0||i==n-1||j==0||j==n-1){
				System.out.print("*");
			}
			else{
				System.out.print(" ");
			}

		}
		System.out.println();

	}
System.out.println("...............................");

/*
    *
   ***
  *****
 *******
*/

for (int i=0;i<n;i++){
	for (int k=1;k<n-i;k++){
		System.out.print(" ");
	}
	for(int j=0;j<=i;j++){
		System.out.print("*");
	}
	for(int l=1;l<=i;l++){
		System.out.print("*");
	}
	System.out.println();

}

	System.out.println("...............................");
	System.out.println("alternate approach");

	// other approach
	// loop should start from 1;

	for (int i=1;i<=n;i++){
		for (int k=1;k<=n-i;k++){
			System.out.print(" ");
		}
		for(int j=1;j<=(2*(i-1)+1);j++){
			System.out.print("*");
		}
		System.out.println();
	}


System.out.println("...............................");


/*
   *
  ***
 *****
*******
 *****
  ***
   *
    
	*/
//upper triangle
	for (int i=1;i<=n;i++){
		for(int l=1;l<=n-i;l++){
			System.out.print(" ");
		}
		for(int j=1;j<=(2*(i-1)+1);j++){
			System.out.print("*");
		}
		System.out.println();
	}

//lower triangle;


	for(int i=1;i<=n-1;i++){
		for(int l=1;l<=i;l++){
			System.out.print(" ");
		}
		for(int j=1;j<=n-i;j++){
			System.out.print("*");}

			for (int k=n-i;k>1;k--){
				System.out.print("*");
			}
		System.out.println();
	}

	System.out.println("...............................");
System.out.println("...............................");
System.out.println("...............................");

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	



	}
		public void Alphabets()
		{  //question based on alphabets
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
		System.out.println("...............................");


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
	
	
	System.out.println("...............................");
	/*
	ABCD
	ABC
	AB
	A
	*/
	for(int i=0;i<n;i++){
		for(int j=0;j<n-i;j++){
			char ch=(char)('A'+j);
			System.out.print(ch);
		}
		System.out.println();
	}
	System.out.println("...............................");
	/*
	DDDD
	CCC
	BB
	A
	*/
	for(int i=n;i>0;i--){
		for(int j=0;j<i;j++){
			
		}
	}
	System.out.println("...............................");

	
	
	}
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

}


















 class  operators{
	public void first(){


		//swaping of two numbers by using third variable
		
		int a=4,b=5;
		int c=a;
		a=b;
		b=c;
		System.out.println(a +" "+b);
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
		// a=5,b=4
	///////////////////////////////////////////////
	// by addition 
	a=a+b;
	b=a-b;
	a=a-b;
			System.out.println(a +" "+b);
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////


//by using logical operators

//a=4,b=5

	a=a^b;
	b=a^b;
	a=a^b;
	
			System.out.println(a +" "+b);
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

// if else 
		/// EVEN ODD
	if (a%2==0){
		System.out.println("EVEN");
	}
	else{
		System.out.println("ODD");
		 /// by using bitwise operators 
		 
		 if((b&1)==0){
			 System.out.println("EVEN");
			 
		 }
		else{
			System.out.println("ODD");
			
			
		}
	}
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
 int i=0;
while(i<=5){
	System.out.println(i);
	if (i==5){

		break;
	}
	i++;
}
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

	while(i>=0){
		System.out.println(i);
		if(i==0){
			break;
		}
		i--;
	}
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
	do{
	System.out.println(i);
		i++;

	}
	while(i<=5);
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

	//greatest of two numbers


int m=863,n=95840;
	System.out.println((m<n)?"m is less than n":"n is less than m");

		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

				//greatest of three number
		int v=50;


		if (m>n&&m>v){
			System.out.println("m is greater");
		}
		else if (n>m&&n>v){
			System.out.println("n is greater");
		
		}
		else{
			System.out.println("v is greater ");
		}

			System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

		//factorial of number

int l=16;
long d=1;
while(l>0){
	d=d*l;
	l--;
}
System.out.println("factorial of "+l+" is "+d);



			System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

			//DIGIT OF NUMBER
	while(m>0){
		int g=m%10;
		System.out.println(g);
		m=m/10;
	}
			System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
int res=0;

		while (n>0){
			int g=n%10;
			res=res+g;
			n=n/10;
			}
	System.out.println("sum of digits is "+res);
	System.out.println(n);
		System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
	//PRODUCT OF DIGITS
n=86;
	int product=1;
	while(n>0){
		int g=n%10;
		product=product*g;
		n=n/10;

	}
	System.out.println("the product of digits is "+product);
			System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
		//ARMSTRONG NUMBER
    n=193;
	int ll=n;
int rse=0;
while(n>0){
	int g=n%10;
	rse=rse+g*g*g;
	n=n/10;
}
System.out.println((rse==ll)?"armstrong number":"not armstrong  number");

	//REVERSINNG OF NUMBER
	int rs=0;
	System.out.println(ll);
	while (ll>0){
		int g=ll%10;
		rs=rs*10+g;
		ll=ll/10;

	}
	System.out.println("reverse of number is "+""+rs);
				System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

	for(int q=1;q<=rs/2;q++){
		if(rs%q==0){
			System.out.println("the divisor of a number is "+q);
		}
	}
			System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////
		
				//PERFECT NUMBER
	
		int per=28,sum=0;
		for(int q=1;q<=per/2;q++){
			if(per%q==0){
				sum=sum+q;
			}
		}
	System.out.println((sum==per)?"perfect number":"not perfect number");

			System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

				//INCREMENT OR DECREAMENT OPERATOR
		System.out.println(sum++);
		System.out.println(sum);
		System.out.println(++sum);
					System.out.println("........................................................");
/////////////////////////////////////////////////////////////////////////////////////

									//PRIME NUMBER 
	
	int usman=17;
	boolean prime=true;
	for(int q=2;q<=usman/2;q++){
		if(usman%q==0){
			prime=false;
		}
}
	if(prime){
		System.out.println("number is prime");

	}
	else{
		System.out.println("not prime");
	}

int llm=5;
int first=0;
int second=1;
System.out.println(first);
System.out.println(second);
for(int mn=0;mn<llm;mn++){
int cc=first+second;
System.out.println(cc);
first=second;
second =cc;

}















	}
}