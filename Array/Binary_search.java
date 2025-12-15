public class Binary_search{

	public static void main(String [] args){
int [] arr={1,2,3,4,5,6,7,8};
int key=4;




// array should be sorted
//usually use for largeer size array
//it divide the array into two parts


int n=arr.length;

int start=0;
int end=n-1;
while(start<end){
int mid=(start+end)/2;
if(arr[mid]==key){
System.out.println(key+"FOUND");
return;
}
 else if(arr[mid]<key){
start=mid+1;
}
else{
end=mid-1;
}
}
System.out.println("NOT FOUND");
}}