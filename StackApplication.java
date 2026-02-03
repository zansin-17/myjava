import java.util.Scanner;
class StackApplication{
    public static void main(String[] args){
	Stack st = new Stack();
	Scanner sc = new Scanner(System.in);
	int[] output;
	output = new int[20];
	int count = 0;
	while( true ){
	    int x = sc.nextInt();
	    if ( x < 0 ) break;
	    // your code
	    if(x != 0){
		st.set(x);
	    }
	    else if(x == 0){
		output[count] = st.pop(x);
		count++;
	    }
	    
	}
	for(int i = 0 ; i < count ; i++){
	    System.out.println(output[i]);
	}
    }
}
