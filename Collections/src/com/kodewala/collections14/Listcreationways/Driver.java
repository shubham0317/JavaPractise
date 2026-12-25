package com.kodewala.collections14.Listcreationways;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver {
  public static void main(String[] args) {
	
	  /*
	   * 1st -> First way of creation list -> dynamic size list
	   */
	  List<String> list = new ArrayList<String>();
	  list.add("Delhi");
	  list.add("Bengaluru");
	  
	  /*
	   * 2nd ->  Second way of creation list - fixed size
	   * if you try to add more element by add it will give error
	   */
	  
	  List<String> list1 = Arrays.asList("BLR","Dl","AHM");
	  //tried to modify by adding gives ->  "main" java.lang.UnsupportedOperationException
	  //list1.add("Mysuru");
	  
	  //tried to do change the existing element it will be possible
	  list1.set(2, "KA");
	  
	  System.out.println(list1);
	  
	  /*
	   * 3rd -> Using collection.unmodified --> no any modification possible by creating this type of list
	   * 
	   */
	  
	  List<String> unmodificatin = Collections.unmodifiableList(list); //Read only operations
	  //unmodificatin.set(0, "jj"); // -> gives error
	  
}
}
