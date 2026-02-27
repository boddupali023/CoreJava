package Practiseproblems;

public class evennumbersrange {

	public static void main(String[] args) {
		// using of i++ , the i++ means the adding by 1
		// but now we use i=i+2 ,that means the adding by 2
//		how to execute this
//		Start: i = 0
//	    Loop runs → print 0
//        Update step: i = i + 2 → now i = 2
//        Loop runs again → print 2
//        Update: i = i + 2 → now i = 4

		for (int i = 0; i <= 10; i = i + 2) {
			System.out.println(i);
		}
	}

}
