class Point{
    int x = 0;
    int y = 0;
    static int X_MIN;
    static int X_MAX;
    static int Y_MIN;
    static int Y_MAX;

    void setX(int v){
	x = v ;
    }
    void setY(int w){
	y = w ;
    }
    int getX(){
	return x;
    }
    int getY(){
	return y;
    }
    void move (int dx, int dy){
	if((x+dx) <= X_MAX && (x+dx) >= X_MIN &&(y+dy) <= Y_MAX && (y+dy) >= Y_MIN){
	x += dx;   
	y += dy;
	}
    }
    
}
