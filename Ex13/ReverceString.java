import java.io.*;
public class ReverceString
{
    public static void main(String[] args) throws IOException
    {
	FileInputStream in = null;
	FileOutputStream out = null;
	try
	    {
		in = new FileInputStream("input.txt");
		out = new FileOutputStream("output.txt");
		int b;
		while((b = in.read()) != -1)
		    {
			out.write(b);
			
		    }
	    }
	finally
	    {
		if(in != null)
		    {
			in.close();
		    }
		if(out != null)
		    {
			out.close();
		    }
	    }
    }

}
