class SimpleList implements Aggregate{
    
    public SimpleNode nil;
    SimpleList(){
	init();
    }
    void init(){
	nil = new SimpleNode();
	nil.setNext(nil);
	nil.setPrev(nil);
    }
    
    SimpleNode listSearch(int key){
	SimpleNode cur = new SimpleNode();
	for(cur = nil.next ; cur != nil ; cur = cur.next){
	    if(cur.key == key)return cur;
	}
	return cur;
    }
    
    void printList(){
	SimpleNode cur;
	cur = nil.next;
	
	for( ;cur != nil ; cur = cur.next){
	    System.out.print(cur.key +" ");
	}
	
	System.out.println();
    }
    
    void delete(int key){

	SimpleNode x;
	x = listSearch(key);
	if(x != nil){
	    x.prev.setNext(x.next);
	    x.next.setPrev(x.prev);	
	}
    }
 
    void insert(int key){
	SimpleNode x;
	x = new SimpleNode();
				 
	x.setNext(nil.next);
	x.setPrev(nil);
	
	x.key = key;
	nil.setNext(x);
	x.next.setPrev(x);
    }
    
    SimpleNode getNil(){
	return  nil;
    }

    
    public Iterator forwardIterator(){
	return new SimpleListForwardIterator(this);
    }
    
    public Iterator backwardIterator(){
	return new SimpleListBackwardIterator(this);
    }
    
}
