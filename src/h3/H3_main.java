package h3;

public class H3_main {
	public static void main(String[] args) {
	
		
		
		int [][] einheiten = {
				{50000,20000,10000,5000,2000,1000,500,200,100,50,20,10,5,2,1},
				{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}
		};
		int input = 773643;
		int rest = input;
		
		
		for (int i = 0; i < 15; i++){
			if (einheiten[0][i] <= rest) {
				 einheiten[1][i] = rest / einheiten[0][i];  
	                rest = rest % einheiten[0][i];
			}
		}
		System.out.println("Zerlegung von " + input + " Cent:");

		for (int i = 0; i < 15; i++) {

		    int wert = einheiten[0][i];
		    int anzahl = einheiten[1][i];

		    if (wert >= 100) {
		        
		        int euro = wert / 100;
		        System.out.printf("%3d Euro : %d Stück\n", euro, anzahl);
		    } else {
		        
		        System.out.printf("%3d Cent : %d Stück\n", wert, anzahl);
		    }
	
		}
	}
}
