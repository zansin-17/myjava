class Queue implements OpenList{
    int arr[];
    int head;
    int tail;

    Queue(){
	arr = new int[100];
	head = 0;
	tail = 0;
    }
    
    public boolean isEmpty(){
	if(head == tail){
	    
	return true;
	
	}
	else return false;
    }
    
    public int pop(){
	
	int x = tail;
	tail++;
	return arr[x];
    }

    public void push(int x){

	arr[head++] = x;
    }
}
