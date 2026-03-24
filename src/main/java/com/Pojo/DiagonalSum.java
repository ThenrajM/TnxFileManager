package com.Pojo;

public class DiagonalSum {
    public static int diagonalSum(int[][] matrix) {
        int n = matrix.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += matrix[i][i];           // main diagonal
            sum += matrix[i][n - 1 - i];   // secondary diagonal
        }

        // if n is odd, center element added twice — subtract once
        if (n % 2 == 1) {
        	int temp;
        	temp =  matrix[n / 2][n / 2];
            sum -= temp;
            System.out.println(temp);
        }

        return sum;
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Diagonal Sum: " + diagonalSum(mat));
    }
}
