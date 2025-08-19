package listAndSetPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListFunctions {
	public static void main(String[] args) {

		//create list
		List<String> list= new ArrayList<String>();

		//add data in the list
		list.add("Apple");
		list.add("Samsung");
		list.add("Vivo");
		list.add("Oneplus");
		list.add("Nothing");

		//get size of the list
		System.out.println("List Size : "+list.size());

		//print the values in list
		for (String MobilePhone : list) {
			System.out.println("Before Removing : "+MobilePhone);	
		}

		//remove data from the list
		list.remove(2);//vivo should be removed
		list.remove("Apple");
		System.out.println("-------------------------");

		//get size of the list
		System.out.println("List Size : "+list.size());

		//print the values in list
		for (String MobilePhone : list) {
			System.out.println("After Removing : "+MobilePhone);	
		}

		//contains
		Boolean isContains=list.contains("Nothing");
		System.out.println("Contains Nothing phone? : "+isContains);

		//get the values from list
		String getValue=list.get(1).toUpperCase();
		System.out.println("get Value : "+getValue);

		//check if list is empty
		System.out.println("Is Empty : "+list.isEmpty());

		System.out.println("-------------------------");

		//sort the list
		Collections.sort(list);
		//print the values in list
		for (String MobilePhone : list) {
			System.out.println("After Sorting : "+MobilePhone);	
		}

		System.out.println("-------------------------");

		//delete all the values from the list
		list.clear();
		//print the values in list
		for (String MobilePhone : list) {
			System.out.println("After Removing : "+MobilePhone);	
		}


	}

}
