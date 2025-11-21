package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int max = 3;
		int minIndex = 2;
		
		int[] numbers = {1,2,3,4,5,6,7,8,30};
		
		for (int i = 0; i < numbers.length; i++) {

		    if (numbers[i]>max) {
		        max = numbers[i];
		       
		    }
		}
		System.out.println("max = " + max);
		System.out.println("minIndex = " + minIndex);
	}

}
