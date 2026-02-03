class Queue {
	
	private int[] elements = new int[10000];
	
	private int top = 0;
	
	private int bottom = 0;
	
	private int length = 0;
	
	public void enqueue(int element) {
		elements[bottom++] = element;
		length++;
	}
	
	public int dequeue() {
		length--;
		return elements[top++];
	}
	
	public int getElementNum() {
		return length;
	}
}
