package listAndSetPractice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetFunctions {

	public static void main(String[] args) {

		//create HashSet
		Set<String> set=new HashSet<String>();

		//add values to the set
		set.add("KTM");
		set.add("BMW");
		set.add("RE");
		set.add("YAMAHA");
		set.add("TRIUMPH");
		set.add("YEDZI");
		set.add("KTM");

		//print values in the set
		for (String Bike : set) {
			System.out.println("Bike Model : "+ Bike);
		}

		System.out.println("--------------------------");

		//create TreeSet
		Set<String> Tset=new TreeSet<String>();

		//add values to the set
		Tset.add("KTM");
		Tset.add("BMW");
		Tset.add("RE");
		Tset.add("YAMAHA");
		Tset.add("TRIUMPH");
		Tset.add("YEDZI");
		Tset.add("KTM");

		//print values in the set
		for (String Bike : Tset) {
			System.out.println("Bike Model : "+ Bike);
		}

		System.out.println("--------------------------");

		//create LinkedHashset
		Set<String> LKset=new LinkedHashSet<String>();

		//add values to the set
		LKset.add("KTM");
		LKset.add("BMW");
		LKset.add("RE");
		LKset.add("YAMAHA");
		LKset.add("TRIUMPH");
		LKset.add("YEDZI");
		LKset.add("KTM");

		//print values in the set
		for (String Bike : LKset) {
			System.out.println("Bike Model : "+ Bike);
		}

		System.out.println("--------------------------");

		//set functions
		set.add("BAJAJ");
		set.remove("RE");
		System.out.println("Contains KTM? : "+set.contains("KTM"));
		System.out.println("Is empty? : "+set.isEmpty());
		set.clear();
		System.out.println("Size : "+set.size());
		
		System.out.println("--------------------------");

		//convert to list 
		List<String> list= new ArrayList<String>(Tset);
		
		//print values in the list
		for (String Bike : list) {
			System.out.println("Bike : "+ Bike);
		}


		//Note:
		//set do not allow duplicate values
		//in Hash set values will print in different order
		//in tree set values will print in alphabetic order
		//in LinkedHashSet values will print in insertion order
		//set don't have get function


	}

}
