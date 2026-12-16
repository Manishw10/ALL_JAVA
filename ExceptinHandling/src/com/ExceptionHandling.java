package com;

import java.io.BufferedReader;
import java.io.FileReader;

public class ExceptionHandling {
	public static void main(String[] args) throws Exception{
		
		
		BufferedReader br =new BufferedReader(new FileReader("a.txt"));
		String s =br.readLine();
		System.out.println(s);
		s=br.readLine();
		System.out.println(s);
		br.close();
		
	
			
		
		
	}
	

	
}
