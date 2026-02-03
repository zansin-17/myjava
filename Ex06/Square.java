class Square extends Shape{
    
 protected Point[] P;
    public Square(Point p1, int width){
	
	P = new Point[4];
	for(int n = 0 ; n < 4 ; n++){
	    P[n] = new Point(0,0);
	}
	P[0] = p1;
	P[1].setX(P[0].getX() + width);
	P[1].setY(P[0].getY());
	P[2].setX(P[1].getX());
	P[2].setY(P[1].getY() + width);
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
