package collectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListMethods {

	public static void main(String[] args) {

		ArrayList<String> ar1 = new ArrayList<String>();
		ar1.add("java");
		ar1.add("Python");
		ar1.add("c#");
		ar1.add("PHP");
		System.out.println(ar1);
		
		ArrayList<String> ar2 = new ArrayList<String>();
		ar2.add("selenium");
		ar2.add("devops");
		System.out.println(ar2);
//		
//		ar1.addAll(ar2);
//		System.out.println(ar1);
//		
//		ar1.addAll(2, ar2);
//		System.out.println(ar1);
//		
//		ar1.clear();
//		System.out.println(ar1);
		
		 ArrayList<String> cloneList =  (ArrayList<String>)ar1.clone();
		 System.out.println(cloneList);
		 
		 System.out.println(ar1.contains("Python"));
		 
		 System.out.println(ar1.contains("C"));
		 
		 System.out.println(ar1.indexOf("PHP")>0);
		 
		 ArrayList<String> list1 = new ArrayList<String>(Arrays.asList("Naveen", "Tommy", "Sony", "Lisa","Naveen" ));
		 System.out.println(list1);
		 
		 int i = list1.lastIndexOf("Naveen");
		 System.out.println(i);
		 
		 list1.remove(1);
		 System.out.println(list1);
		 
		 list1.remove("Lisa");
		 System.out.println(list1);

		 list1.retainAll(Collections.singleton("Naveen"));
		 
		 ArrayList<Integer> numbers = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13));
		 
		 ArrayList<Integer> sublist = new ArrayList<Integer>(numbers.subList(2, 6));
		 System.out.println(sublist);
		 
		 ArrayList<String> newList = new ArrayList<String>(Arrays.asList("Naveen", "Tommy", "Sony", "Lisa","Robert" ));
		 
		 Object[] arr = newList.toArray();
		 System.out.println(Arrays.toString(arr));
		 
		 for (Object o : arr) {
			 System.out.println(o);
		 }
		 
//		 System.out.println(numbers);
//		 numbers.removeIf(num -> num%2 == 0 );
//		 System.out.println(numbers);
//		 
//		 numbers.removeIf (num -> num%2 == 1);
//		 System.out.println(numbers);
	} 

}
