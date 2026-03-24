package com.Pojo;

public class TransposeMatrix 
{
	public static void transpose(int[][]matrix) 
	{
		int rows = matrix.length;
		int cols = matrix[0].length;
		
		int [][] ans = new int[cols][rows];
		
		for(int i =0;i<rows; i++) 
		{
			for(int j=0;j<cols;j++) 
			{
				ans[j][i] = matrix[i][j];
				
			}
		}
        for (int[] row : ans) 
        {
            for (int val : row) System.out.print(val + " ");
            
            System.out.println();
        }
		
	}

	public static void main(String[] args) {
		int [][] matrix = 
			{
					{1,2,3},
					{4,5,6}
			};
		System.out.println(matrix.length);
		//transpose(matrix);
	

	}

}
