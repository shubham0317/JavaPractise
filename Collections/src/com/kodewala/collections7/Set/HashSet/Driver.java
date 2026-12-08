package com.kodewala.collections7.Set.HashSet;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	
	/*
	 * Default size is 16
	 * Default Load Factor (LF) --> 75% or 0.75 of the capacity
	 * So ThreashHold be 75 percent of 16 means --> 12 that is ThreshHold
	 * Ones you exceed the ThreshHold (ThreashHold > 12) the capacity will increased by double means
	 * the  new Capacity will be 16 * 2 => 32
	 */

	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		set.add("BLR1");
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12");
		set.add("BLR13");
	}
}
