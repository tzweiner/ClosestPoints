
public class Client {
	
	public static void main(String[] args) {
		
		PointSet test = new PointSet(10, 10, 10);

		System.out.println("Divide and Conquer: " + test.closestPointsDC());
		System.out.println("Brute Force: " + test.closestPointBF());
	}
}