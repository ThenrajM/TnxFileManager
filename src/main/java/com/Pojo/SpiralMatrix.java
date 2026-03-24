package com.Pojo;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix 
{
    public static void main(String[] args) 
    {
        int[][] mat = 
        	{ 
        			
        		{1,2,3,12}, 
        		{45,26,38,23}, 
        		{4,5,6,56}, 
        		{7,8,9,67} 
        		
        	};
        printSpiral(mat);
    }
    static void printSpiral(int[][] matrix)
    {
    	int colstart   = 0;
    	int colend     = matrix[0].length-1;
    	int rowstart   = 0;
    	int rowend     = matrix.length-1;
    	
    	List<Integer> ans = new ArrayList<>();
    	
    	while(colstart<=colend && rowstart<=rowend) 
    	{
    		for(int i = colstart;i<=colend;i++) 
    		{
    			ans.add(matrix[rowstart][i]);
    		}
    		rowstart++;
    		for(int i = rowstart;i<=rowend;i++) 
    		{
    			ans.add(matrix[i][colend]);
    		}
    		colend--;
    		if(rowstart<=rowend) 
    		{
    			for(int i = colend;i>=colstart;i--) 
        		{
        			ans.add(matrix[rowend][i]);
        		}
        		rowend--;
    			
    		}
    		if(colstart<=colend) 
    		{
        		for(int i = rowend;i>=rowstart;i--) 
        		{
        			ans.add(matrix[i][colstart]);
        		}
        		colstart++;
    			
    		}   		
    		
    	}
 	
    	System.out.println(ans);  	
    }
}
