public class SimpleNode{
    int key;
    SimpleNode next;
    SimpleNode prev;
    
    void setNext(SimpleNode next){
	this.next = next;
	
    }
    
    void setPrev(SimpleNode prev){
	this.prev = prev;
    }

    void setKey(int key){
	this.key = key;
    }

    SimpleNode getNext(){
	return  next;
    }

    SimpleNode getPrev(){
	return prev;
    }

    int getKey(){
	return key;
    }
}
