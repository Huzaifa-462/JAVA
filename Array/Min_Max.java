public class Min_Max{
public static void main(String [] args){
int [] arr={9,8,7,6,5,1,10,11};
int max=arr[0],min=arr[0];
int n=arr.length;
if(n==0){
return;
}
for(int i=0;i<n;i++){
if(arr[i]>max){
max=arr[i];
}
else if(arr[i]<min){
min=arr[i];
}


}
System.out.println("max "+max+" min "+min);
}
}