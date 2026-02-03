abstract class Entity{
    
    private String name;
    private int size;
    public String getname(){
	return name;
    }
    public abstract void rename(String name){this.name = name;}
    public abstract int getSize(){
    }
}
}
