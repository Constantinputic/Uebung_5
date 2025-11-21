package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] matrix = {
			    {1, 2, 3},
			    {4, 5, 6},
			    {7, 8, 9}
			};
		
		// (a) Jedes Element um 1 erhöhen
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] += 1;
            }
        }

        System.out.println("Matrix nach Erhöhung um 1:");
        printMatrix(matrix);
        
        
        
	
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
        }
        System.out.println("Summe aller Elemente: " + sum);

        
        
        int[][] matrix1 = {
			    {1, 2, 3},
			    {4, 5, 6},
			    {7, 8, 9}
			};
        
        
	        
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] rotated = new int[cols][rows]; // Neue Matrix für die Drehung

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotated[j][rows - 1 - i] = matrix1[i][j];
            }
        }

        System.out.println("Matrix nach 90 Grad Drehung:");
        printMatrix(rotated);
    }

    // Hilfsmethode zum Ausgeben der Matrix
    public static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
}
	        

