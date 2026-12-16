package javaBasics;

import java.util.HashMap;
import java.util.Scanner;

public class Practice {
	public 	static void main(String[] args) {



		System.out.println('a'+1);
		Scanner cs=new Scanner(System.in);
		int[] a={10,20};
		swap(a);
		System.out.println(a[0]+" "+a[1]);
		
	}
	
	static void swap(int[] a) {
		int t=a[0];
		a[0]=a[1];
		a[1]=t;
	}
}
