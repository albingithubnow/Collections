package collectionFramework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicates {
public static void main(String[] args) {
	
	ArrayList<Integer> numbers  = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9,8,7,6,5,4,3,21,1,5,9));
	
	LinkedHashSet<Integer> linkedHash = new LinkedHashSet<Integer>(numbers);
	
	ArrayList<Integer> numWithoutDuplicates = new ArrayList<Integer>(linkedHash);
	System.out.println(numWithoutDuplicates);
	   
	//streams
	ArrayList<Integer> markList  = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5,6,7,8,9,8,7,6,5,4,3,21,1,5,9));
	List<Integer> marksUnique	= markList.stream().distinct().collect(Collectors.toList());
	System.out.println(marksUnique);
	
}
}
