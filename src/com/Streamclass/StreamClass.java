package com.Streamclass;

import java.util.*;
import java.util.Arrays;

interface a{
	default void ap() {
		System.out.println("ap");
	}
	static void sm() {
		System.out.println("sm");
	}
}

public class StreamClass implements a {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> arraylist=Arrays.asList(1,2,3);
		
		arraylist.forEach(System.out::println);
		System.out.println(arraylist.stream()
									.map(i->i*1)
								     .filter(i->i==2)
								     .reduce(0, (c,e)->c+e));
		
		a an=new StreamClass();
		an.ap();
		a.sm();	
		
		
		
	}

}
