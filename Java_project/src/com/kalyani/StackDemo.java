package com.kalyani;

import java.util.Stack;

public class StackDemo {
 public static void main(String[] args) {
	 Stack<String> books = new Stack<String>();
	 books.push("C++");
	 books.push("paython");
	 books.push("Java");
	 System.out.println("Books in Stack:"+books);
	 
	 //top book
	 System.out.println("Top Book in Stack:"+books);
	 
	 //Remove books
	 System.out.println("Removed Book:"+ books.pop());
	 System.out.println("Removed Book:"+ books.pop());
	 
	 //Remaining books
	 System.out.println("Remaining Books:"+ books);
 }

	 
	 
 
 }

