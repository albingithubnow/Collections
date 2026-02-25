package collectionFramework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SysnchronizedArrayList {
public static void main(String[] args) {
	
 	
//List<String> nameList = Collections.synchronizedList(new ArrayList<String>());
List<String> nameList = Collections.synchronizedList(new ArrayList<String> ());
	
nameList.add("java");
nameList.add("Python");
nameList.add("Ruby");

synchronized (nameList) {

	Iterator <String> it = nameList.iterator();
	while (it.hasNext()) {
		System.out.println(it.next());
	}
}

CopyOnWriteArrayList<String> empList = new CopyOnWriteArrayList<String>();
empList.add("Tom");
empList.add("Steve");
empList.add("Naveen");

Iterator<String> it = empList.iterator();
while (it.hasNext()) {
	System.out.println(it.next());
}
}
}
