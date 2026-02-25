package hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class BasicHashMap {
public static void main(String[] args) {
	
	HashMap<String , String> capitalMap = new HashMap<String, String>();
	capitalMap.put("India", "Delhi");
	capitalMap.put("USA", "Washington");
	capitalMap.put("UK", "London");
	capitalMap.put("UK", "London11");
	capitalMap.put(null, "Berlin");
	capitalMap.put(null, "LA");
	capitalMap.put("Russia", null);
	capitalMap.put("France", null);
	
	System.out.println(capitalMap.get("USA"));
	System.out.println(capitalMap.get("UK"));
	System.out.println(capitalMap.get(null));
	System.out.println(capitalMap.get("France"));    
	
	Iterator<String> it  = capitalMap.keySet().iterator();
	
	while (it.hasNext()) {
	String keys = it.next();
	String values = capitalMap.get(keys);
	System.out.println("key :"+keys+" value :"+values);
	}

	Iterator<Entry<String,String>> it1 = capitalMap.entrySet().iterator();

	while (it1.hasNext()) {
		Entry<String, String> entry = it1.next();
		System.out.println("key = "+entry.getKey()+" Value = "+ entry.getValue());
	}
	
	// iterate using lamda Expression
	
//	capitalMap.forEach(k,v) -> Sytem.out.println ("key ---> " +k+" value-----> " +v);
}
}
