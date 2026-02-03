import java.util.Scanner;

class PrimeFactorizer{
    public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int num = sc.nextInt();
	int N = num;
	System.out.print( num +": ");
	
	for(int prime = 2; prime*prime <= N ; prime++){
	    if(num %prime != 0){
		continue;
	    }
	    int count = 0;
	    //System.out.println(prime);
	    while(num % prime == 0){
		count++;
		num /= prime;
		//	System.out.print(num + " "+prime +" ");
	    }
	      System.out.print(prime + "^"+ count +" ");
	}
	System.out.print("\n");
    }
}
