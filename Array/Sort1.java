public class Sort1{
	public static void main(String[] args){
	int [] arr={1,0,2,1,1,0,2,0,2,1};
	int n=arr.length;
	int count0=0,count1=0;
	for(int i:arr){
	if (i==0){
	count0++;
	}
	else if(i==1){
	count1++;
	}
	}
	for(int i=0;i<count0;i++){
	arr[i]=0;
	System.out.print(arr[i]+" ");
	}
	
	for(int i=count0;i<count0+count1;i++){
	arr[i]=1;
	System.out.print(arr[i]+" ");
	}
	
	for(int i=count0+count1;i<n;i++){
	arr[i]=2;
	System.out.print(arr[i]+" ");
	}
	}
}