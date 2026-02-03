import java.util.Scanner;
class GasStationApplication{
    public static void main(String[] args){
	new GasStationApplicatiohn().run();
    }
    void run(){
	Que listque = new Que();
	Scanner sc = new Scanner(System.in);
	int N = sc.nextInt();
	int M = sc.nextInt();

	for(int i = 0 ; i < M ; i++){
	    int n = sc.nextInt();
	    int m = sc.nextInt();
	    if(n == 0){
		listque.dequene();
		
	    }
	    
	    else if(n == 1){
		
		listque.inquene(m);

	    }
	}
    }

}


