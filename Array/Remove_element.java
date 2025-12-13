public class Remove_element{
	public static void main(String[] args){
	int [] arr={7,8,9,10,11};
	int position=2,n=arr.length;
	for(int i=position;i<n-1;i++){
	arr[i]=arr[i+1];
	}
	arr[n-1]=0;
	for(int i=0;i<n;i++){
	System.out.print(arr[i]+" ");
	}
	}
	


}