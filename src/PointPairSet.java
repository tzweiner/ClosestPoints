//This represents a small set of point pairs

import java.util.*;


public class PointPairSet extends HashSet<PointPair> {

	public PointPairSet(){
		
	}
	
	public PointPairSet( PointPairSet s){

		super(s);
	}
	
	//clears the pointpairset
	public void clean(){
		
		Iterator iter = this.iterator();
		while(iter.hasNext()){
			iter.next();
			iter.remove();
		}
	}
	
	public void addAll(PointPairSet other){
		
		Iterator<PointPair> iter = other.iterator();
		
		while(iter.hasNext())
			add(iter.next());
	}

	public double getDistance(){
		Iterator<PointPair> iter = this.iterator();
		return iter.next().distance();
	} 

}
