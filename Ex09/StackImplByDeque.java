class StackImplByDeque implements Stack {
    
    private Deque deque;
    StackImplByDeque(){
	this.deque = new DequeImplByDLL();
    }
    
    public void push(int x){
	deque.insertFront(x);
    }
    
    public int pop(){
	int a = deque.back();
	deque.removeBack();
	return a;
    }
    
    public int top(){
	return deque.size();
    }
    
    public int size(){
	return deque.size();
    }
    
    public boolean empty(){
	return deque.empty();
    }
}
