class Stack {
    int top;
    int arr[];

    Stack(int size){
	arr = new int[size];
	top = -1;
	
    }

    public  boolean isEmpty(){
	if(top < 0){
	    
	return true;
	
	}
	else return false;
    }
    
   public int pop() throws StackUnderflowException {
       if(isEmpty()){
	   throw new StackUnderflowException();
       }
       
       return arr[top--];
    }
    
    public void push(int x) throws StackOverflowException
    {
	if(arr.length  == top + 1){
	    throw new StackOverflowException(x);
	}
	arr[++top] = x;
    }

    
}
