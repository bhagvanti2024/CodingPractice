package com.practice;

public class Second_Largest_Number {
	/*
	 * Question: Find the Second Largest Number in an Array Problem statement:
	 * 
	 * Write a Java program to find the second-largest distinct number in an integer
	 * array without using built-in sorting methods.
	 * 
	 * Example 1: Input: {10, 25, 5, 40, 30}
	 * 
	 * Output: 30
	 * 
	 * 
	 * Example 2: Input: {10, 10, 5, 8, 8}
	 * 
	 * Output: 8
	 */
	public static void main(String arg[]) {
		int[] numbers = {10, 25, 5, 40, 30};
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int i=0; i < numbers.length; i++) {
			if(numbers[i] > largest ) {
				secondLargest = largest;
				largest = numbers[i];
				
			}else if(numbers[i] > secondLargest && numbers[i] != secondLargest) {
				secondLargest =numbers[i];
			}
		}
		if(secondLargest == Integer.MIN_VALUE) {
			System.out.println("Second Largest value not found!");
			
		}else {
			System.out.println("Second Largest value is: " + secondLargest);
		}
		
	}

}
