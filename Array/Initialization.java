public class Initialization{
	public static void main(String[] args){
	// initialize array
	int n=5;
	int [] arr=new int[n];
	for(int i=0;i<n;i++){
	arr[i]=i+1;
	
	}
	// print the array
	for(int i: arr){
	System.out.print(i +" ");
	}
	System.out.println();
	}
}