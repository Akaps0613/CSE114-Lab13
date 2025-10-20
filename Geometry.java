package Lab13;

import java.util.Scanner;

public class Geometry {
	public static double getTriangleArea(double[][] points) {
		double a = Math.sqrt(Math.pow(points[1][0] - points[0][0], 2) + Math.pow(points[1][1] - points[0][1], 2));
		double b = Math.sqrt(Math.pow(points[2][0] - points[1][0], 2) + Math.pow(points[2][1] - points[1][1], 2));
		double c = Math.sqrt(Math.pow(points[0][0] - points[2][0], 2) + Math.pow(points[0][1] - points[2][1], 2));
		double s = (a + b + c) / 2;

		double areaSqaured = (s * (s - a) * (s - b) * (s - c));
		
		if (areaSqaured <= 1e-10) {
			return 0;
		}
		return Math.sqrt(areaSqaured);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter x1, y1, x2, y2, x3, y3: ");
		double[][] points = new double[3][2];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 2; j++) {
				points[i][j] = scanner.nextDouble();
			}
		}
		double area = getTriangleArea(points);
		if (area == 0) {
			System.out.println("The three points are on the same line.");
		} else {
			System.out.printf("The area of the triangle is %.2f", area);
		}
	}

}
