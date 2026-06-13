package Selenium;

import java.util.ArrayList;      //filter, map, match, collect methods, terminal operta ?
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Streamconcept {    // complete streams concept
	// @Test

	public void regular() { // public means it can be accessed from other classes. void indicates the method
							// does not return a value.
		ArrayList<String> names = new ArrayList<String>();
		names.add("sai");
		names.add("arjun");
		names.add("aditya");
		names.add("uma");
		names.add("vinay");
		int count = 0;

		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("a")) {
				count++;
			}
		}
		System.out.println(count);
	}

	//@Test
	public void streamFilter() {

		ArrayList<String> names = new ArrayList<String>();
		names.add("sai");
		names.add("arjun");
		names.add("aditya");
		names.add("uma");
		names.add("vinay");

		// all array list moving to stream, can process it very quick do the opeartions
		// parallely
		// assign this arraylist to streams,stream - collection of strings
		// filter - filter based upton the condition
		// lamda experssion
		// left side declaring the parameter, right side specify the action
		// below operation called a intermediate operation
		// count data type is long
		Long c = names.stream().filter(s-> s.startsWith("a")).count();
		System.out.println(c);
		// instead of creating 1 collection converting into stream, applying
		// there is no life for intermedicate op if there is no terminal op
		// terminal operation will execute only if inter op(filter) retuns true
		// w ecan create stream
		// how to use filter in stream API
		long d = Stream.of("sai", "arjun", "aditya", "uma", "vinay").filter(s -> {
			s.startsWith("a");
			return true;
		}).count(); // created a stream, with stream API
		System.out.println(d);
		// print all th names of array list
		// names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		names.stream().filter(s -> s.length() > 4).limit(1).forEach(s -> System.out.println(s));
	}

  //@Test    //terminal opertaions limit, count, sort
  public void streamMap()
  {
	  
	  ArrayList<String> names = new ArrayList<String>();
	  names.add("man");
		names.add("don");
		names.add("kiran");
		names.add("women");
		names.add("hema");
		
	  //uma to UMA
	  //print names of ends with a  with uppercase, MAP method - orginal stream to value how u want
	  Stream.of("sai", "arjun", "aditya", "uma", "vinay").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
      .forEach(s->System.out.println(s));
	  // print names which have 1st letter as with uppercase and sorted
	  
	 List<String> names1 = Arrays.asList("sai", "arjun", "aditya", "uma", "vinay"); // set of array list coverting that array to the list
      names1.stream().filter(s->s.startsWith("a")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
  
      //merge into 2 different to 1 list, method is concat, convert to stream, can use concat, 2streams
       Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
    //  newStream.sorted().forEach(s->System.out.println(s));
       boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("vinay")); // .anyMatch operation iterates over the elements of the newStream
       System.out.println(flag); //anyMatch() method check all elements in stream,returns a boolean value.
       Assert.assertTrue(flag);
       
  
  
  }
   @Test   //collect method - collect ur results, convert it back into anylist
   public void streamCollect()
   {
	  List<String> ls = Stream.of("sai", "arjun", "aditya", "uma", "vinay").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
	   .collect(Collectors.toList());
	   System.out.println(ls.get(0));
	  
	   List<Integer> values = Arrays.asList(3,4,5,7,3,8,8,7); 
	   //print unique num from this array
	   //sort the array - 3rd index, distinct() gives unique value
	 List<Integer> li  =  values.stream().distinct().sorted().collect(Collectors.toList());
	   System.out.println(li.get(2));
   }
  
  
    

}


