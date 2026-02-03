class Point{
    private int x;
    private int y;
    public Point(int x, int y){
	this.x = x;
	this.y = y;
    }

    public int getX(){
	return x;
    }

    public int getY(){
	return y;
    }
	
    
    public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public boolean equals(Object obj){
	if(obj == null)return false;
	else if(super.equals(obj))return true;
	else if(getClass() == obj.getClass()){
	    Point oa  =(Point)obj;
	    return oa.getX() == x && oa.getY()== y;
	}
	else return false;
    }
    
}
