class Parallelogram extends Shape{
    
    protected Point[] P;
    public Parallelogram(Point p1, Point p3,int width){
	
	P = new Point[4];
	
	P[0] = p1;
	P[1] = new Point(P[0].getX() + width , P[0].getY());
	P[2] = p3;
	P[3] = new Point(0,0);
	P[3].setX(P[2].getX() - width);
	P[3].setY(P[2].getY());
	
    }
    public void print(){
	
	System.out.println("(" + P[0].getX() +","+ P[0].getY() + ")-" + "(" + P[1].getX() +"," +P[1].getY() + ")-" + "(" + P[2].getX() +","+ P[2].getY() + ")-" + "(" + P[3].getX() +"," +P[3].getY() + ")");
	
    }
    public void move(int dx, int dy){
	
	for(int i = 0 ; i < 4 ; i++){
	    P[i].setX(P[i].getX() + dx);
	    P[i].setY(P[i].getY() + dy);
	}
	
}     
}
