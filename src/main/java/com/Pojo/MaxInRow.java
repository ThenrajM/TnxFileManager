package com.Pojo;

public class MaxInRow 
{
    public static void main(String[] args) 
    {
        int[][] mat = 
        	{
        		{3,5,9},
        		{1,2,11},
        		{7,8,0}
        		
        	};
        for (int i = 0; i < mat.length; i++) 
        {
            int max = mat[i][0];
            for (int j = 1; j < mat[i].length; j++) 
            {
                if (mat[i][j] > max) max = mat[i][j];
            }
            System.out.println("Max in row " + (i+1) + ": " + max);
        }
    }
}
