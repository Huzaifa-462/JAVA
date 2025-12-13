public class MissingNumber{
	public static void main(String[] args){
	int[] arr={1,2,0,4,5};
	int n=arr.length;
	int actualsum=n*(n+1)/2;
	for(int i: arr){
	actualsum-=i;
	}
	System.out.println(actualsum);
	}
}