public class Findelement{
	public static void main(String[] args){
	int [] arr={7,8,9,1,2,3};
	int key=5;
	for(int i:arr){
	if(i==key){
	System.out.print(key+" found");
	return;
	}
	
}
System.out.print(key+ " not found");
	}
}