public class StackOverflowException extends Exception{
    
    public StackOverflowException(int e){
    super("Overflow." + e +" can not be pushed ");
    }
}
