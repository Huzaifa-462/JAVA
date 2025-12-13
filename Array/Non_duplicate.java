public class Non_duplicate{
	public static void main(String[] args){
	//by Ex-or operator
	int [] arr={1,2,1,2,3,5,3};
	int res=0;
	for(int i:arr){
		res=res^i;
	}
	System.out.print(res);
	
	}

}