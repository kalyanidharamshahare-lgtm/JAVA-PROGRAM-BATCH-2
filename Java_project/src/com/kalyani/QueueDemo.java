package com.kalyani;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {
		
		Queue<String> queue = new LinkedList<>();
		
		queue.offer("Kalyani");
		queue.offer("Kalyani");
		queue.offer("Kalyani");
		
		System.out.println(queue);
		
	}
	
	}
