package com.ibm.ws.lumberjack.badness;

import java.io.IOException;
import java.time.Instant;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Spinny servlet runs a particular number of threads (specified in the URL field) 
 * where after each thread that is created, a delay will occur (also specified in the URL field)
 */
@WebServlet("/Spinny")
public class Spinny extends HttpServlet implements Runnable {
	private static final long serialVersionUID = 1L;
	private static volatile boolean finished = false;
	private static int threadsToRun = 0;
	
	public Spinny() {
	        
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Extract the delay and number of threads to create -- specified within the URL
		String delayAsString = request.getParameter("delay");
		String threadsAsString = request.getParameter("threads");
		int delay = 0;
		
		// Convert values into Integer format
		try {
			if (delayAsString != null) {
				delay = Integer.valueOf(delayAsString);
			}
			if (threadsAsString != null) {
				threadsToRun = Integer.valueOf(threadsAsString);
			}
		} catch (NumberFormatException e) {
		}
		
		
		// Create start time
		long startTime = Instant.now().toEpochMilli()/1000;
		Thread[] listOfThreads = new Thread[threadsToRun];
		
		
		// Create threads
		for(int i = 0; i < threadsToRun; i++) {
			Spinny spinny = new Spinny();
			listOfThreads[i] = new Thread(spinny);
		}
		
		// Run threads
		for(int i =0; i < threadsToRun; i++) {
			
			long currentTime = Instant.now().toEpochMilli()/1000;
			
			// Only one thread should be ran every interval of (delay) seconds
			while( ((startTime+(delay*(i))) - currentTime) > 0) {
				//wait in this loop until we can run the next thread
				currentTime = Instant.now().toEpochMilli()/1000;
			}
			listOfThreads[i].start();
		}
		
		// Now break the loop that the threads are trapped in
		finished = true;
		
		// End threads
		for(int i =0; i < threadsToRun; i++) {
			
			if(listOfThreads[i] != null && !listOfThreads[i].isInterrupted()) {
				listOfThreads[i].interrupt();
			}
		}
				
		
	}
			
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	// Force all threads to run within this method
	// Threads will run in this method until the last thread is executed to run
	@Override
	public void run() {
		while(!finished) {
			// Stay in this loop until all threads have been executed
		}
		
	}
			

}
