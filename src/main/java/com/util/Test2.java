package com.util;

 

public class Test2 
{
	
	
	public static void main(String[] args) 
	{
		int[][] nums = {{1,2,3},{4,5,6},{7,8,9}};
		
		int suma = 0;
		
		for(int i = 0; i < nums.length ; i++)
			for(int j = 0; j < nums.length ; j++)
			{
				System.out.println("suma = " + suma + " + nums[" + i + "][" + j + "]= " + nums[i][j]);
				 suma += nums[i][j];
			}
		
		
		System.out.println("la suma es: " + suma);
		
		
	}
	
	
	
	

}
