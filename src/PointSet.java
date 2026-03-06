

import java.util.*;
//You may assume that all Points are unique.
public class PointSet extends ArrayList<Point> {

	
	public PointSet(){

	}

	public PointSet(PointSet l){

		super(l);
	}

	public PointSet(int xMax, int yMax, int num){

		Random r = new Random();

		for(int i = 1; i <= num; i++){

			int x = r.nextInt(xMax + 1);
			int y = r.nextInt(yMax + 1);
			Point toAdd = new Point(x,y);

			if(!contains(toAdd))
				this.add(new Point(x,y));
			else
				i--;

		}
	}
	
	//joins this pointset with another
	public PointSet union(PointSet set){

		PointSet ret = new PointSet(set);
		for(Point p: this){
				ret.add(p);
		}
		return ret;
	}
	
	//finds identical points in this set and the other
	public PointSet intersection(PointSet set){

		PointSet ret = new PointSet();
		for(Point p : this){
			if(set.contains(p))
				ret.add(p);
		}
		return ret;
	}
	
	//compares all points against each other to find the closest pairs
	public PointPairSet closestPointBF(){
		
		PointPairSet ret = new PointPairSet();
		
		double smallestDistance = Double.MAX_VALUE;
		
		for (int i = 0; i < this.size() - 1; i++) {
			
			for (int o = i + 1; o < this.size(); o++) {
				
				Point p1 = get(i);
				Point p2 = get(o);
				double dist = p1.distance(p2);
				
				if (dist < smallestDistance) {
					
					ret.clean();
					ret.add(new PointPair(p1, p2));
					smallestDistance = dist;
				}
				else if (dist == smallestDistance) {
					
					ret.add(new PointPair(p1, p2));
				}
			}
		}
		
		return ret;
	}


	// sorts by X if XComparator object is passed in
	// sorts by Y if YComparator object is passed in
	// this sort runs in O(nlogn)
	public void sortPoints(Comparator<Point> compareMethod){
		
		Collections.sort(this,compareMethod);
	}
	
	//finds the closest pairs of points in O(nlogn) time
	public PointPairSet closestPointsDC() {
		
		PointSet xOrder = new PointSet(this);
		xOrder.sortPoints(new XComparator());
		
		PointSet yOrder = new PointSet(this);
		yOrder.sortPoints(new YComparator());
		
		return closestPointsHelp(xOrder, yOrder, 0, xOrder.size() - 1);
	}
	
	private PointPairSet closestPointsHelp(PointSet xOrder, PointSet yOrder, int start, int end) {
		
		if (yOrder.size() == 2) {
			
			PointPairSet toRet = new PointPairSet();
			toRet.add(new PointPair(yOrder.get(0), yOrder.get(1)));
			
			return toRet;
		}
		if (yOrder.size() == 3) {
			
			return yOrder.closestPointBF();
		}
		
		int middleIndex = (start + end) / 2;
		int midPointX = xOrder.get(middleIndex).getX();
		int midPointY = xOrder.get(middleIndex).getY();
		
		//split yOrder
		PointSet yOrderLeft = new PointSet();
		PointSet yOrderRight = new PointSet();
		//populate yOrder per xOrder sorting
		for (int p = 0; p < yOrder.size(); p++) {
			
			if (yOrder.get(p).getX() < midPointX) {
				
				yOrderLeft.add(yOrder.get(p));
			}
			else if (yOrder.get(p).getX() > midPointX) {
				
				yOrderRight.add(yOrder.get(p));
			}
			else {
				
				if (yOrder.get(p).getY() <= midPointY) {
					
					yOrderLeft.add(yOrder.get(p));
				}
				else {
					
					yOrderRight.add(yOrder.get(p));
				}
			}
		}
		
		//compare and return smaller distance
		PointPairSet leftSmallestPointPairSet = closestPointsHelp(xOrder, yOrderLeft, start, middleIndex);
		PointPairSet rightSmallestPointPairSet = closestPointsHelp(xOrder, yOrderRight, middleIndex + 1, end);
		
		PointPairSet smallestDistPointPairSet = new PointPairSet();
		double smallestDist;
		double leftSmallestDist = leftSmallestPointPairSet.getDistance();
		double rightSmallestDist = rightSmallestPointPairSet.getDistance();
		
		if (leftSmallestDist < rightSmallestDist) {
			
			smallestDistPointPairSet.addAll(leftSmallestPointPairSet);
			smallestDist = leftSmallestDist;
		}
		else if (leftSmallestDist > rightSmallestDist) {
			
			smallestDistPointPairSet.addAll(rightSmallestPointPairSet);
			smallestDist =  rightSmallestDist;
		}
		else {
			
			smallestDistPointPairSet.addAll(leftSmallestPointPairSet);
			smallestDistPointPairSet.addAll(rightSmallestPointPairSet);
			smallestDist =  rightSmallestDist;
		}
		
		PointSet theStrip = new PointSet();
		
		for (Point p : yOrder) {
			
			if (p.getX() >= midPointX - leftSmallestDist && p.getX() <= midPointX + rightSmallestDist) {
				
				theStrip.add(p);
			}
		}
		
		for (int i = 0; i < theStrip.size(); i++) {
			
			for (int j = i + 1; j < theStrip.size(); j++) {
				
				if (Math.abs(theStrip.get(i).getY() - theStrip.get(j).getY()) > smallestDist) {
					
					j = theStrip.size() + 1;
				}
				else if (theStrip.get(i).distance(theStrip.get(j)) < smallestDist) {
					
					smallestDist = theStrip.get(i).distance(theStrip.get(j));
					smallestDistPointPairSet.clean();
					smallestDistPointPairSet.add(new PointPair(theStrip.get(i), theStrip.get(j)));
				}
				else if (theStrip.get(i).distance(theStrip.get(j)) == smallestDist){
					
					smallestDistPointPairSet.add(new PointPair(theStrip.get(i), theStrip.get(j)));
				}
			}
		}
		
		return smallestDistPointPairSet;
	}
}
