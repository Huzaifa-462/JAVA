public class Reverse{
	public static void main(String[] args){
	
	int[] arr={1,2,3,4,5,6};
	int n=arr.length;
				int start=0,end=n-1;

	while(start<end){

	int temp=arr[start];
	 arr[start]=arr[end];
	 arr[end]=temp;
	start++;
	end--;
	
	
	}
	
	// result
	for(int i:arr){
	System.out.print(i+" ");
	}
}}