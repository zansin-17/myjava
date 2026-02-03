class Que{
    
    private int[] elements = new int[10000];   
    private int head = 0;
    private int tail = 0;
    private int length = 0;
    
    public void inqueue(int element) {
		elements[tail] = element;
		length++;
		if(tail +1 == elements.length){
		    tail = 0;
		}
		else{
		    tail++;
		}
	}
    
    public int dequeue() {
	length--;
	int outnum = head;
	if(head +1 == elements.length){
	    head = 0;
	}
	else{
	    head++;
	}
	return elements[outnum];
    }
    
    public int getelement() {
	return length;
    }
    
}

