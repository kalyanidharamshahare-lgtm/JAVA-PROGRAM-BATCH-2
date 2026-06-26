package com.kalyani;

class Women{
	void work() {
		System.out.println("women is workingh");
	}

 class Teacher extends Women {
	 void work() {
		 System.out.println("women is teaching!");
	 }
 }
 
 
 public class Polymorphism1{
	 public static void main(String[]args) {
		 Women w = new Women();
		 w.work();
	 }

	}

}

