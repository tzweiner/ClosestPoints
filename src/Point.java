

import java.util.*;

public class Point {
	
	private int x; 
	private int y; 
	
	public Point(){

		x = 0;
		y = 0;
	}
	
	public Point(int someX, int someY){

		x = someX;
		y = someY;
	}
	
	public Point(Point p){

		x = p.x;
		y = p.y;
	}

	//returns distance from another point
	public double distance(Point p){

		return Math.sqrt(Math.pow(p.x-x, 2) + Math.pow(p.y-y, 2));
	}
	
	public int getX(){

		return x;
	}
	
	public int getY(){

		return y;
	}
	
	//changes point's x and y
	public void set(int someX, int someY){

		x = someX;
		y = someY;
	}
	
	//determines if the point is in the same spot as another
	public boolean equals(Object o){
	
		if(!(o instanceof Point))
			return false;

		Point p = (Point)o;
		return (x == p.x && y == p.y);
	}
	
	//creates a hashcode for this point
	public int hashCode(){
		return 31*x +y;
	}
	
	
	public String toString(){

		return "[" + x + ", " + y + "]";
	}
	
}
