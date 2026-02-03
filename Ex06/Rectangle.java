class Rectangle extends Shape{
    
protected Point[] P;
public Rectangle(Point p1, Point p3){

    P = new Point[4];
    int length;

    length = p3.getX() - p1.getX();

    
    P[0] = p1;
    P[1] = new Point(P[0].getX() +length, P[0].getY());
    P[2] = p3;
    P[3] = new Point(P[2].getX() - length ,P[2].getY());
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
