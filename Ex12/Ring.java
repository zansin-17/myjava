import java.util.Scanner;

public class Ring
{
    public static void main(String[] args)
    {
	Scanner s = new Scanner(System.in);
	
	char ring[] = s.next().toCharArray();
	char in[] = s.next().toCharArray();
	int judge;
	int i;
	Boolean isgood = false;
	
	for(i = 0 ; i < ring.length ; i++)
	    {
		judge = 1;
		for(int j =0 ; j < in.length ; j++)
		    {
			if(ring[(i+j)%ring.length] != in[j])
			    {
				judge =  -1;
				break;
			    }
		    }
		if(judge == 1)
		    {
			isgood = true;
			System.out.println("YES");
			break;
		    }
	    }
	/* judge == -1 is error*/
	if(!isgood)
	    {
		System.out.println("No");
	    }
	
    }
}

