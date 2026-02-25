package hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CompareHashMap {

	public static void main(String[] args) {

		HashMap<Integer, String> map1 = new HashMap<Integer, String>();
		map1.put(1, "A");
		map1.put(2, "B");
		map1.put(3, "C");
		
		HashMap<Integer, String> map2 = new HashMap<Integer, String>();
		map2.put(3, "C");
		map2.put(1, "A");
		map2.put(2, "B");
		
		HashMap<Integer, String> map3 = new HashMap<Integer, String>();
		map3.put(1, "A");
		map3.put(2, "B");
		map3.put(3, "C");
		map3.put(3, "D");
		
		System.out.println(map1.equals(map2));
		System.out.println(map1.equals(map3));
		
		System.out.println(map1.keySet().equals(map2.keySet())); 
		System.out.println(map1.keySet().equals(map3.keySet()));
		
		
		HashMap<Integer, String> map4 = new HashMap<Integer, String>();
		map4.put(1, "A");
		map4.put(2, "B");
		map4.put(3, "C");
		map4.put(4, "D");
		
		HashSet<Integer> combineKeys = new HashSet<Integer>();                                               
		combineKeys.addAll(map4.keySet());
		combineKeys.removeAll(map1.keySet())   ;
		System.out.println(combineKeys);             
		
		
		HashMap<Integer, String> map5 = new HashMap<Integer, String>();
		map1.put(1, "A");
		map1.put(2, "B");
		map1.put(3, "C");
		
		HashMap<Integer, String> map6 = new HashMap<Integer, String>();
		map2.put(4, "A");
		map2.put(5, "B");
		map2.put(6, "C");
		
		HashMap<Integer, String> map7 = new HashMap<Integer, String>();
		map3.put(1, "A");
		map3.put(2, "B");
		map3.put(3, "C");
		map3.put(3, "C");
		
	//compare maps by values
		
	//duplicatesa are not allowed
		System.out.println(new ArrayList<>(map5.values()).equals(new ArrayList<>(map6.values())) );
		System.out.println(new ArrayList<>(map5.values()).equals(new ArrayList<>(map7.values())));
	
	
	}

}
