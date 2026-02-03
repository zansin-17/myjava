class Stack{
    int[] array = new int[20];
    int point = 1;
	
    void set(int x){
	point++;
	array[point] = x;
    }

    int pop(int x){
	int popnum;
	popnum = array[point];
	point--;
	return popnum;
    }
}
