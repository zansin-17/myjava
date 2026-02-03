class Circle extends Shape {
 protected Point[] P;
 protected int rad;
 public Circle(Point p1,int radius){
    P = new Point[1];
    P[0] = p1;
    rad = radius;
 }
 public void print(){
    System.out.println("(" + P[0].getX() + "," + P[0].getY() +") radius =" + rad );
 }

 public void move(int dx , int dy){
    P[0].setX(P[0].getX() + dx);
    P[0].setY(P[0].getY() + dy);
 }
}


