class Stack implements OpenList{
    int top;
    int arr[];

    Stack(){
	arr = new int[100];
	top = -1;
	
    }

    public  boolean isEmpty(){
	if(top < 0){
	    
	return true;
	
	}
	else return false;
    }
    
   public int pop(){

        return arr[top--];
    }
    
    public void push(int x)
    {
	arr[++top] = x;
    }
    
}
