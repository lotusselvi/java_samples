package OopsConcepts;

public class MarksNormalizer {
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int [] marks = { 95, 76, 88, 100};
		for (int i=0; i<marks.length; i++) {
			System.out.println(marks[i]+"\t"); 
			marks[i] = Math.min(100, marks[i]+5);
		}
		System.out.println("After ading 5 ");
		for(int i: marks) 
		{ 
			System.out.println(i);
		}
	}

}
