import java.io.*;
import java.util.Scanner;

public class IOExercise
{
    public static void main(String[] args)throws IOException
    {
	Scanner sc = new Scanner(System.in);
	BufferedReader a =null;
	
	try
	    {
		FileWriter out = new FileWriter("number.data");
		BufferedWriter b = new BufferedWriter(out);
		PrintWriter p = new PrintWriter(b);
		a = new BufferedReader(new FileReader("number.data"));
		String s;
		
		System.out.println("Enter the number:");
		Double n = sc.nextDouble();
		Double num;
		
		num = (Double)Math.sqrt(n);
		System.out.print("Square root of "+ n +" is ");
		p.println(num);
		p.close();;
		
		System.out.println("The square root value "+ num + " is written to the file \"number.data \". ");	
		
		System.out.print("The value read from te file \"number.data\" is ");
		while((s = a.readLine()) != null) System.out.println(s);
		System.out.println("Square of " + num + " is "+ num*num);
	    }
	catch(Exception e)
	    {
		System.out.println(e);
	    }
	finally
	    {
		if(a!=null)a.close();
	    }
    }
}
