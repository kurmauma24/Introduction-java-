package Selenium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class Practise {

	//@Test   //1. How can you find all even numbers from a list using streams?
	public void even() {

		List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		List<Integer> even = integers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println(even);
	}

//	@Test //2. How can you convert all strings in a list to uppercase using streams?
     
	public void uppercase() {
		
		List<String> name =  Arrays.asList("uma", "sai", "vinayaka");
		name.stream().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
	}

 //   @Test //3. How can you count the number of strings in a list that start with the letter 'A' using streams?
    
    public void startwitha() {
    	
    	List<String> list = Arrays.asList("amu", "sai", "vinay", "arjun");
    	list.stream().filter(s->s.startsWith("a")).forEach(s->System.out.println(s));
    }
    
  //  @Test //4. How can you sort a list of integers in ascending order using streams 
    public void asceorder() {
 
    	List<Integer> numb = Arrays.asList(1, 33, 93, 3, 0);
    	numb.stream().sorted().forEach(s->System.out.println(s));
    }
    
  //  @Test // 5. How can you find the maximum number from a list using streams?

   public void maxnumbers() {
    	
    	List<Integer> maximin = Arrays.asList(100, 400, 8, 1000, 222);
//    	Optional<Integer> maxnum = maximin.stream().max(Integer::compareTo);
//    	maxnum.ifPresent(max-> System.out.println(maxnum));
    	    // or
        Integer maxnumbers = Collections.max(maximin); // Using Collections.max() to find the maximum number
        System.out.println(maxnumbers);
    }
    
   // @Test //6.how can you filter and print all strings from a list that end , start with the letter 'a' using streams?
    
    public void endwitha() {
    	  
    	   List<String> la = Arrays.asList("uma", "ama", "sai"); 
    	   la.stream().filter(s->s.endsWith("a")).forEach(s->System.out.println(s));
    	   la.stream().filter(s->s.startsWith("a")).forEach(s->System.out.println(s));
    }
	
   // @Test //7. How can you calculate the sum of all integers in a list using streams?
    
    public void calSum() {
    	
    	List<Integer> sumnumber = Arrays.asList(2, 4, 6, 10);
    	
    	  int sum = sumnumber.stream().mapToInt(Integer::intValue) // Map Integer to int
                  .sum();                     // Sum all the ints
    	  System.out.println("Sum: " + sum);
    
    }
  
    
    @Test //How can you check if all numbers in a list are positive using streams?
    
    public void listPositive() {
    	
    	List<Integer> list = Arrays.asList(2, 4, 6, -7);
    	 boolean allPositive = list.stream().allMatch(num -> num > 0); // Check if each number is > 0
      System.out.println(allPositive);
    	
    }
}
