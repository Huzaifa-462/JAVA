public class Selection_sort{
	public static void main(String[] args){
	int[] arr={7,8,9,2,1,3};
	int n=arr.length;
	for(int i=0;i<n;i++){
	int min=i;;
	
	for(int j=i+1;j<n;j++){
	if (arr[min]>arr[j]){
	min=j;
	}
	
	}
	if(min==i){
	break;
	}
	int temp=arr[i];
	 arr[i]=arr[min];
	arr[min]=temp;
	}
	for(int i:arr){
	System.out.print(i+" ");
	}
	}

}