class TwirlingRobot{
    int x;
    int y;
    int dir;
    
    void initialize(int a,int b,int c)
    {
	x = a;
	y = b;
	dir = c;
    }

    void move(){
	if(dir == 0 && y > -4)y--;
	else if(dir == 1 && x < 4)x++;
	else if(dir == 2 && y < 4 )y++;
	else if(dir == 3 && x > -4)x--;

    }
    
    void turnRight(){
	if(dir < 3)dir++;
	else dir = 0;

    }

    void turnLeft(){
	if(dir > 0 )dir--;
	else dir = 3;
    }
  
    void printLocation()
    {
	System.out.println("("+ x + "," + y + ")");
    }
}
