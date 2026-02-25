package collectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ArrayListConcepts {
public static void main(String[] args) {
	
	ArrayList<Object> ar = new ArrayList<Object>();
	ar.add(100);
	ar.add(200);
	ar.add("Testing");
	ar.add('t');
	ar.add(12.33);
	ar.add(true);
	
	System.out.println(ar);
	
	System.out.println(ar.get(2));
//	System.out.println(ar.get(6));
	
	System.out.println(ar.size());
	System.out.println("lowwest Index  " + 0);
	System.out.println("Highest Index  " + (ar.size()-1));
	
	ar.add(400);
	ar.add(500);
	
	System.out.println(ar.size());
	
	ArrayList<Integer> numbers = new ArrayList<Integer> (Arrays.asList (10,20,30,40,50));
	for (int i = 0; i<numbers.size();i++) {
		System.out.println(numbers.get(i));
	}
	
	for(Integer n : numbers) {
		System.out.println(n);
	}
	
	Iterator<Integer> it = numbers.iterator();
	while(it.hasNext()) {
		System.out.println(it.next());
	}
	
	ArrayList<String> names = new ArrayList<String>(Arrays.asList("java", "python", "c++", "php"));
	System.out.println(names);
	System.out.println(names.size());
}
}
