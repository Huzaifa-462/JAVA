public class Bubble_sort{
	public static void main(String[] args){
	// it move max value from left to right
	int [] arr={1,2,3,4,5,6};
	boolean flag=true;
	int n=arr.length;
	for(int i=0;i<n-1;i++){
	for(int j=0;j<n-i-1;j++){
	if(arr[j]>arr[j+1]){
	int temp=arr[j];
	arr[j]=arr[j+1];
	arr[j+1]=temp;
	flag=false;
	}
	if(flag){
	
	break;
	}
	}
	}
	for(int i:arr){
	System.out.print(i+" ");
	}
	}

}