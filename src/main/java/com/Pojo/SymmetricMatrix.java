package com.Pojo;

import java.util.Arrays;

public class SymmetricMatrix 
{
	public static void main(String[] args) 
	{
		int [][] arr = {
				{1,2,3},{6,4,5},{3,5,6}
		};
		
		if(isSymmetric(arr)) {
			System.out.println("the given " + Arrays.deepToString(arr) + "  is symmetric");
		}
		else {
			System.out.println("the given " + Arrays.deepToString(arr) + "  is nonsymmetric");
		}
		
	}
	
	public static boolean isSymmetric(int[][] arr) 
	{
		
		int n = arr.length;
		for(int i =0;i<n;i++) {
			for(int j= 0;j<n;j++) {
				if(arr[i][j]!= arr[j][i]) {
					return false;
				}
			}
		}		
		return true;
		
	}

}
