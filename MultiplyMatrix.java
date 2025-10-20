package Lab13;

import java.util.Scanner;

public class MultiplyMatrix {

	public static double[][] multiplyMatrix(double[][] a, double[][] b) {
		double[][] answer = new double[a.length][a[0].length];
		// loop for the row
		for (int i = 0; i < 3; i++) {
			// loop for the column
			for (int j = 0; j < 3; j++) {
				double current = 0.0;
				// loop for adding up the elements
				for (int x = 0; x < 3; x++) {
					current += a[i][x] * b[x][j];
				}
				answer[i][j] = current;
			}
		}
		return answer;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double[][] a = new double[3][3];
		double[][] b = new double[3][3];
		double[][] answer = new double[3][3];

		// Receive matrix1 by user
		System.out.print("Enter matrix1: ");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				a[i][j] = scanner.nextDouble();
			}
		}

		// Receive matrix2 by user
		System.out.print("Enter matrix2: ");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				b[i][j] = scanner.nextDouble();
			}
		}
		answer = multiplyMatrix(a, b);
		System.out.println("Multiplication of the matrices is: ");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.printf("%.1f ", answer[i][j]);
			}
			System.out.println();
		}

	}

}
