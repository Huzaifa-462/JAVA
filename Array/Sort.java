public class Sort{
	public static void main(String[] args){
	int[] arr={1,1,0,0,1,0,1};
	int n=arr.length;
	int count0=0;
	for(int i: arr){
	if(i==0){
	count0++;
	}
	
	}
	for(int i=0;i<count0;i++){
	arr[i]=0;
	System.out.print(arr[i]+ " ");
	}
	for(int i=count0;i<n;i++){
	arr[i]=1;
	System.out.print(arr[i]+ " ");
	}
	
	}
}