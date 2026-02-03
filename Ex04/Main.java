import java.util.Scanner;

public class Main{
    
    public static void main(String[] args){
	
	Scanner sc = new Scanner(System.in);
	
	int N = sc.nextInt();
	int M = sc.nextInt();
	
	Que[] laneque = new Que[N];
	
	for(int i = 0 ; i < N ; i++){
	    laneque[i] = new Que();
	}
	
	for(int i = 0 ; i < M ; i++){
	    int n = sc.nextInt();
	    int m = sc.nextInt();
	    
	    if(n == 0){
		m--;
		
		int finishcar = laneque[m].dequeue();
		System.out.println(finishcar);
	    }
	    else if(n == 1){
		int minlane = 0;
		
		for(int j = 0 ; j < N ; j++){
		    if(laneque[minlane].getelement() > laneque[j].getelement()){
			minlane = j;
		    }
		}
		
		laneque[minlane].inqueue(m);
	    }
	}

    }
}
