package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int n = 500;
		int original = n;
		int digits = 3;
		
		
		if (n == 0) {
            digits = 1;
        } else {
            digits = 0;
            while (n > 0) {
                n = n / 10;
                digits++;
            }
        }
		System.out.println("digits = " + digits);
		
		
		int[] a = {0,0,0,0,0,0,0,0,0};   
        n = original;           

        int index = 8;         

        while (n > 0) {
            a[index] = n % 10;  
            n = n / 10;         
            index--;            
        }
		
        System.out.print("a = { ");
        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println("}");
        
	}

}
