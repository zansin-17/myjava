class MovingPoint{

    private int x;
    private int y;
    private int vx;
    private int vy;

    public MovingPoint{
	this.x = 0;
	this.y = 0;
	this.vx = 0;
	this.vy = 0;
    }

    public void setX(int a){
	x = a;
    }
    
    public void setY(int b){
	y = b;
    }

    int getX(){
	return x;
    }

    int getY(){
	return y;
    }

    int getdistance(Point p){
	return	sqrt((x - p.x)*(x-p.x) + (y - p.y)*(y - p.y))
    }

    System.out.println(p.x +", "+ p.y);
    

}
